package com.example.demo.bfhl.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.bfhl.dto.BfhlRequest;
import com.example.demo.bfhl.dto.BfhlResponse;
import com.example.demo.bfhl.service.BfhlService;

@RestController
public class BfhlController {

    private final BfhlService bfhlService;

    public BfhlController(BfhlService bfhlService) {
        this.bfhlService = bfhlService;
    }

    @PostMapping("/bfhl")
    public BfhlResponse processData(
            @RequestBody BfhlRequest request,
            @RequestHeader(value = "X-Request-Id", required = false) String requestId) {

        return bfhlService.processData(request, requestId);
    }
}