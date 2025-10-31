package com.sad.coder.controller;

import com.sad.coder.dto.FinePolicyRequest;
import com.sad.coder.entity.FinePolicy;
import com.sad.coder.service.FinePolicyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/fine-policies")
@RequiredArgsConstructor
public class FinePolicyController {

    private final FinePolicyService finePolicyService;

    @PostMapping
    public ResponseEntity<FinePolicy> addFinePolicy(@Valid @RequestBody FinePolicyRequest request) {
        FinePolicy policy = finePolicyService.addFinePolicy(request);
        return ResponseEntity.ok(policy);
    }
}
