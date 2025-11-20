package com.main.consumer;

import com.main.dto.Customer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaMessageListener {

    Logger logger = LoggerFactory.getLogger(KafkaMessageListener.class);

//    @KafkaListener(topics = "kafa-test_topic-4", groupId = "my-group")
//    public void consume(String message){
//        logger.info("Consumer consume the message {}.", message);
//
//    }

    @KafkaListener(topics = "customer", groupId = "customer-group_id")
    public void cunsumCustomer(Customer customer){
        logger.info("Customer consumed the object : {}.", customer);
    }

}
