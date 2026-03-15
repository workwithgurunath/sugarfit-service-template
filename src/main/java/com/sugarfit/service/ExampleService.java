package com.sugarfit.service;

import org.springframework.stereotype.Service;

import com.sugarfit.dto.ExampleRequest;
import com.sugarfit.dto.ExampleResponse;

import lombok.extern.slf4j.Slf4j;
 
@Service
@Slf4j
public class ExampleService {
    public ExampleResponse processData(ExampleRequest request) {
        String requestId = java.util.UUID.randomUUID().toString();
        // Write processing logic here like saving to database
        log.info("Request received for user: {}", request.getUserId());
        return new ExampleResponse("SUCCESS", requestId);
    }
}