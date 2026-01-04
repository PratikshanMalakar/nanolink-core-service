package com.nanolink.nanolink_core_service.service;

import com.nanolink.nanolink_core_service.dto.ShortenUrlRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class UrlShortenerService {


    public ResponseEntity<?> shortenLink(ShortenUrlRequest request) {
        return ResponseEntity.ok("Request received to shorten: "+request);
    }

    public ResponseEntity<Void> enlargeLink(String shorturl) {
        HttpHeaders headers = new HttpHeaders(); headers.add("Location", "https://discord.com");
        return new ResponseEntity<>(headers, HttpStatus.PERMANENT_REDIRECT);
    }
}
