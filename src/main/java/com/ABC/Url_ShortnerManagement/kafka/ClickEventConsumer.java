package com.ABC.Url_ShortnerManagement.kafka;

import com.ABC.Url_ShortnerManagement.dto.event.ClickEvent;
import com.ABC.Url_ShortnerManagement.entity.UrlClickStats;
import com.ABC.Url_ShortnerManagement.repository.UrlClickStatsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ClickEventConsumer {

    private final UrlClickStatsRepository statsRepository;

    @KafkaListener(topics = "url-click-events", groupId = "analytics-group")
    public void consume(ClickEvent event) {

        UrlClickStats stats = statsRepository
                .findById(event.shortCode())
                .orElse(
                        UrlClickStats.builder()
                                .shortCode(event.shortCode())
                                .clickCount(0L)
                                .build()
                );

        stats.setClickCount(stats.getClickCount() + 1);
        stats.setLastClickedAt(event.clickedAt());

        statsRepository.save(stats);

        System.out.println("Analytics Updated : " + event.shortCode());
    }
}