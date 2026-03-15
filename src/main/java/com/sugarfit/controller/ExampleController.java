package com.sugarfit.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.sugarfit.dto.ExampleRequest;
import com.sugarfit.dto.ExampleResponse;
import com.sugarfit.service.ExampleService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
 
@RestController
@RequiredArgsConstructor
public class ExampleController {
    private final ExampleService exampleService;
 
    @PostMapping("/example")
    public ResponseEntity<ExampleResponse> process(@Valid @RequestBody ExampleRequest request) {
        return ResponseEntity.ok(exampleService.processData(request));
    }
}
