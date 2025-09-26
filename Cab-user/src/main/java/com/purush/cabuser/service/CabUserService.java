package com.purush.cabuser.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class CabUserService {

    @KafkaListener(topics = "cab-location", groupId = "user-group")
    public void getKafkaMessage(final String message){
        System.out.println(message);
    }
}
