package com.ABC.Url_ShortnerManagement.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UrlClickStats {

    @Id
    private String shortCode;

    private Long clickCount;

    private LocalDateTime lastClickedAt;
}