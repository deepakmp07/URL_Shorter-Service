package com.ABC.Url_ShortnerManagement.repository;

import com.ABC.Url_ShortnerManagement.entity.UrlClickStats;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UrlClickStatsRepository
        extends JpaRepository<UrlClickStats, String> {
}
