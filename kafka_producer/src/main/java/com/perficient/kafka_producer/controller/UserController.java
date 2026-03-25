package com.perficient.kafka_producer.controller;

import com.perficient.kafka_producer.dto.UserDTO;
import com.perficient.kafka_producer.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    public void createUser(@RequestBody UserDTO userDTO) {
        log.info("Received request to create user: {}", userDTO);
        userService.publishUser(userDTO);
    }
}
