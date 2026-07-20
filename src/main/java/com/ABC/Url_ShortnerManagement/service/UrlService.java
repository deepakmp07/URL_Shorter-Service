package com.ABC.Url_ShortnerManagement.service;

import com.ABC.Url_ShortnerManagement.dto.CreateUrlRequest;
import com.ABC.Url_ShortnerManagement.dto.CreateUrlResponse;
import com.ABC.Url_ShortnerManagement.entity.Url;
import com.ABC.Url_ShortnerManagement.repository.UrlRepository;
import com.ABC.Url_ShortnerManagement.util.Base62Encoder;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.ReactiveRedisOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.concurrent.TimeUnit;

@Service
@Transactional
public class UrlService {

    private final MeterRegistry meterRegistry;
    private final Counter urlCounter;

    private final RedisTemplate<String,String> redisTemplate;
    private final UrlRepository urlRepository;

    public UrlService(RedisTemplate<String, String> redisTemplate, UrlRepository urlRepository, MeterRegistry meterRegistry) {
        this.urlRepository = urlRepository;
        this.redisTemplate = redisTemplate;
        this.meterRegistry = meterRegistry;
        this.urlCounter = Counter.builder("url.created")
                .description("Number of URLs shortened")
                .register(meterRegistry);
    }

    @Value("${app.base-url}")
    private String baseUrl;

    public CreateUrlResponse shorten(CreateUrlRequest request) {

        // Step 1 : Check if URL already exists
        Optional<Url> existingUrl =
                urlRepository.findByOriginalUrl(request.url());

        if (existingUrl.isPresent()) {

            return new CreateUrlResponse(
                    baseUrl + "/" + existingUrl.get().getShortCode()
            );
        }

        // Step 2 : Create entity
        Url url = Url.builder()
                .originalUrl(request.url())
                .build();

        // Step 3 : Save to generate database ID
        urlRepository.save(url);

        // Step 4 : Generate Base62 short code
        String shortCode =
                Base62Encoder.encode(url.getId());

        // Step 5 : Update entity
        url.setShortCode(shortCode);

        urlRepository.save(url);

        // Step 6 : Return response
        return new CreateUrlResponse(
                baseUrl + "/" + shortCode
        );
    }

    public String getOriginalUrl(String shortCode) {

        // 1. Check Redis first
        String cachedUrl = redisTemplate.opsForValue().get(shortCode);

        if (cachedUrl != null) {
            return cachedUrl;
        }

        // 2. If not in Redis → DB
        Url url = urlRepository.findByShortCode(shortCode)
                .orElseThrow(() -> new RuntimeException("Not found"));

        // 3. Store in Redis
        redisTemplate.opsForValue().set(
                shortCode,
                url.getOriginalUrl(),
                10,
                TimeUnit.MINUTES
        );

        return url.getOriginalUrl();
    }

    public Url getByShortCode(String shortCode) {

        return urlRepository.findByShortCode(shortCode)
                .orElseThrow(() ->
                        new RuntimeException("Short URL not found"));
    }
}