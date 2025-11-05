package com.kafka.ConsumerApplication.service;

import lombok.extern.log4j.Log4j2;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Log4j2
public class ConsumerService {
    @KafkaListener(topics = "randomMessages",groupId = "con-grp-id")
    public void consume1(String message) {
        log.info("Consumer1 received message: " + message);
    }
    @KafkaListener(topics = "randomMessages",groupId = "con-grp-id")
    public void consume2(String message) {
        log.info("Consumer2 received message: " + message);
    }
    @KafkaListener(topics = "randomMessages",groupId = "con-grp-id")
    public void consume3(String message) {
        log.info("Consumer3 received message: " + message);
    }
    @KafkaListener(topics = "randomMessages",groupId = "con-grp-id")
    public void consume4(String message) {
        log.info("Consumer4 received message: " + message);
    }
    @KafkaListener(topics = "randomMessages",groupId = "con-grp-id")
    public void consume5(String message) {
        log.info("Consumer5 received message: " + message);
    }

}
