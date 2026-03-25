package com.perficient.kafka_producer.service;

import com.perficient.model.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class KafkaProducerService {

    private final KafkaTemplate<String, User> kafkaTemplate;

    public void sendUser(User user) {
        log.info("Sending User message: {}", user);
        kafkaTemplate.send("users-topic", user.getId().toString(), user);
    }
}
