package org.example;

public class KafkaApp {
    public static void main(String[] args) {
        Thread t1 = new Thread(new ServiceRequestConsumer("c1"));
        Thread t2 = new Thread(new ServiceRequestConsumer("c2"));

        t1.start();
        t2.start();
    }
}
