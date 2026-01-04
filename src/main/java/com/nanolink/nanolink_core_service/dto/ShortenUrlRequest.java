package com.nanolink.nanolink_core_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ShortenUrlRequest {
    private String url;
}
