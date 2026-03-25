package com.perficient.kafka_producer.service;

import com.perficient.kafka_producer.dto.UserDTO;
import com.perficient.model.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {

    private final KafkaProducerService kafkaProducerService;

    public void publishUser(UserDTO userDTO) {
        log.info("Mapping UserDTO to Avro User and publishing: {}", userDTO);
        
        User userAvro = User.newBuilder()
                .setId(userDTO.getId())
                .setFirstName(userDTO.getFirstName())
                .setLastName(userDTO.getLastName())
                .setEmail(userDTO.getEmail())
                .build();
        
        kafkaProducerService.sendUser(userAvro);
    }
}
