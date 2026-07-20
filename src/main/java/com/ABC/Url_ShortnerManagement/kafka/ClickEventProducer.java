package com.ABC.Url_ShortnerManagement.kafka;

import com.ABC.Url_ShortnerManagement.dto.event.ClickEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ClickEventProducer {

    private final KafkaTemplate<String, ClickEvent> kafkaTemplate;

    public ClickEventProducer(KafkaTemplate<String, ClickEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendClickEvent(String shortCode) {

        ClickEvent event = new ClickEvent(
                shortCode,
                LocalDateTime.now()
        );

        kafkaTemplate.send("url-click-events", event);
    }
}