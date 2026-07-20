package com.ABC.Url_ShortnerManagement.controller;

import com.ABC.Url_ShortnerManagement.dto.CreateUrlRequest;
import com.ABC.Url_ShortnerManagement.dto.CreateUrlResponse;
import com.ABC.Url_ShortnerManagement.entity.Url;
import com.ABC.Url_ShortnerManagement.kafka.ClickEventProducer;
import com.ABC.Url_ShortnerManagement.service.UrlService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/urls")
@RequiredArgsConstructor
public class UrlController {

    private final UrlService urlService;
    private final ClickEventProducer clickEventProducer; // ✅ ADD THIS

    @PostMapping
    public ResponseEntity<CreateUrlResponse> shorten(
            @Valid @RequestBody CreateUrlRequest request) {

        CreateUrlResponse response = urlService.shorten(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirect(
            @PathVariable String shortCode) {

        Url url = urlService.getByShortCode(shortCode);

        clickEventProducer.sendClickEvent(shortCode);

        return ResponseEntity
                .status(HttpStatus.FOUND)
                .location(URI.create(url.getOriginalUrl()))
                .build();
    }

}