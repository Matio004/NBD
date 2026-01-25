package org.example;

import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.example.repository.RedisRepository;

import java.time.Duration;
import java.util.Collections;
import java.util.Properties;

public class ServiceRequestConsumer implements Runnable {
    private final KafkaConsumer<String, String> consumer;
    private final String consumerId;

    public ServiceRequestConsumer(String consumerId) {
        this.consumerId = consumerId;

        Properties properties = new Properties();
        properties.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9192,localhost:9292,localhost:9392");
        properties.put(ConsumerConfig.GROUP_ID_CONFIG, "analytics_group");
        properties.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class.getName());
        properties.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class.getName());
        properties.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest");

        this.consumer = new KafkaConsumer<>(properties);
        this.consumer.subscribe(Collections.singletonList(KafkaServiceManager.TOPIC));
    }

    @Override
    public void run() {
        try {
            while (true) {
                ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(100));
                for (ConsumerRecord<String, String> record: records) {
                    System.out.printf(
                            "Consumer %s (id: %s) polled from partition %d, offset %d\n",
                            consumerId, consumer.groupMetadata().memberId(),
                            record.partition(), record.offset()
                            );
                    ServiceRequestEvent event = RedisRepository.getJsonb()
                            .fromJson(record.value(), ServiceRequestEvent.class);
                    saveToAnalytics(event);
                }
            }
        } finally {
            consumer.close();
        }
    }

    private void saveToAnalytics(ServiceRequestEvent event) {
        System.out.println("Zapisano do bazy analitycznej zgłoszenie ID: " + event.getRequest().getId());
    }
}
