package com.example.device_service.exception;

public class DeviceNotFoundException extends RuntimeException {
    public DeviceNotFoundException(String s) {
        super(s);
    }
}
