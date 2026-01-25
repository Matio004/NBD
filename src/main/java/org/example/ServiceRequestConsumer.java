package org.example;

import com.mongodb.client.MongoCollection;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.bson.Document;
import org.example.repository.MongoRepository;

import java.time.Duration;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Properties;

public class ServiceRequestConsumer extends MongoRepository<Document> implements Runnable {
    private final KafkaConsumer<String, String> consumer;
    private final String consumerId;

    private final MongoCollection<Document> collection;

    public ServiceRequestConsumer(String consumerId) {
        super();
        this.collection = getMongoDatabase().getCollection("analytics");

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
                    Document document = Document.parse(record.value())
                            .append("processedAt", new Date());
                    collection.insertOne(document);
                }
            }
        } finally {
            consumer.close();
        }
    }

    @Override
    public boolean create(Document object) {
        return false;
    }

    @Override
    public Document read(long key) {
        return null;
    }

    @Override
    public boolean update(Document object) {
        return false;
    }

    @Override
    public boolean delete(long id) {
        return false;
    }

    @Override
    public List<Document> findAll() {
        return List.of();
    }
}
