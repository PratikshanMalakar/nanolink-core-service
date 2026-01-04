package com.nanolink.nanolink_core_service.dto;

public class ConflictException extends RuntimeException {
    public ConflictException(String message) {
        super(message);
    }
}
