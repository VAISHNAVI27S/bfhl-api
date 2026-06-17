package com.example.demo.bfhl.service;

import com.example.demo.bfhl.dto.BfhlRequest;
import com.example.demo.bfhl.dto.BfhlResponse;

public interface BfhlService {
    BfhlResponse processData(BfhlRequest request, String requestId);
}