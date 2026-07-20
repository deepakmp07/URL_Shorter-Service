package com.ABC.Url_ShortnerManagement.dto.event;

import java.time.LocalDateTime;

public record ClickEvent(
        String shortCode,
        LocalDateTime clickedAt
) {
}