package com.theodo.trainings.cowokerlogic.infra.messaging;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class BasicKafkaConsumer {

    @KafkaListener(topics="SipiosCoworkerHRAPI-1.0.0-processNewCoworker", groupId="coworker-logic")
    public void listenSipiosCoworkerTopic(String message){
        System.out.println("Received message within groupId coworker-logic : "+ message);
    }
}
