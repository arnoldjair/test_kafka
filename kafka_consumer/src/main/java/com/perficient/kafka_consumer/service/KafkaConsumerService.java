package com.perficient.kafka_consumer.service;

import com.perficient.model.User;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class KafkaConsumerService {

    @KafkaListener(topics = "users-topic", groupId = "user-consumer-group")
    public void consume(ConsumerRecord<String, User> record) {
        log.info("Consumed message from topic {}: key = {}, value = {}", record.topic(), record.key(), record.value());
        User user = record.value();
        log.info("Processing User: {} {} ({})", user.getFirstName(), user.getLastName(), user.getEmail());
    }
}
