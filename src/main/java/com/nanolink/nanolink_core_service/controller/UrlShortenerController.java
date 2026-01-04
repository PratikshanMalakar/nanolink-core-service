package com.nanolink.nanolink_core_service.controller;

import com.nanolink.nanolink_core_service.dto.*;
import com.nanolink.nanolink_core_service.service.UrlShortenerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;

@RestController
@RequestMapping("/api/v1/url")
public class UrlShortenerController {

    @Autowired
    private UrlShortenerService urlShortenerService;

    @PostMapping("/shorten")
    public ResponseEntity<?> shortenLink(@RequestBody ShortenUrlRequest request) {
        try{
            return urlShortenerService.shortenLink(request);
        } catch (BadRequestException | ConflictException | ForbiddenException | ResourceNotFoundException |
                 UnauthorizedException e) {
            throw e;
        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @GetMapping("")
    public ResponseEntity<Void> enlargeLink(@RequestParam String shorturl) {
        try{
            return urlShortenerService.enlargeLink(shorturl);
        } catch (BadRequestException | ConflictException | ForbiddenException | ResourceNotFoundException |
                 UnauthorizedException e) {
            throw e;
        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
