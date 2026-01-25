package org.example;

import org.apache.kafka.clients.admin.Admin;
import org.apache.kafka.clients.admin.AdminClientConfig;
import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.Producer;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.serialization.StringSerializer;
import org.bson.Document;
import org.example.mapper.ServiceRequestMapper;
import org.example.repository.RedisRepository;

import java.util.Collections;
import java.util.Properties;
import java.util.concurrent.ExecutionException;

public class KafkaServiceManager implements AutoCloseable {
    public static final String TOPIC = "service_requests";
    private final Producer<String, String> producer;

    public KafkaServiceManager() {
        Properties properties = new Properties();
        properties.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9192,localhost:9292,localhost:9392");
        properties.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());
        properties.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());
        properties.put(ProducerConfig.ACKS_CONFIG, "all");

        this.producer = new KafkaProducer<>(properties);
        createTopic();
    }

    private void createTopic() {
        Properties properties = new Properties();
        properties.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9192");
        try (Admin admin = Admin.create(properties)) {
            NewTopic newTopic = new NewTopic(TOPIC, 3, (short) 3);
            admin.createTopics(Collections.singleton(newTopic)).all().get();
        } catch (ExecutionException | InterruptedException e) {
            System.out.println("Topic exists");
        }
    }

    public void sendRequestEvent(ServiceRequestEventMgd event) {
        Document eventDoc = new Document("servicePoint", event.getServicePoint())
                .append("request", ServiceRequestMapper.mgdToDocument(event.getRequest()));
        producer.send(new ProducerRecord<>(TOPIC,
                String.valueOf(event.getRequest().getClient().getId()),
                eventDoc.toJson()));
    }

    @Override
    public void close() throws Exception {
        producer.close();
    }
}
