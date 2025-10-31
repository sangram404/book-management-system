package com.sad.coder.service;

import com.sad.coder.dto.FinePolicyRequest;
import com.sad.coder.entity.FinePolicy;
import com.sad.coder.repository.FinePolicyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FinePolicyService {

    private final FinePolicyRepository finePolicyRepository;

    public FinePolicy addFinePolicy(FinePolicyRequest request) {

        return finePolicyRepository.findByCategory(request.getCategory())
                .map(existing -> {
                    existing.setFinePerDay(request.getFinePerDay());
                    return finePolicyRepository.save(existing);
                })
                .orElseGet(() -> {
                    FinePolicy newPolicy = FinePolicy.builder()
                            .category(request.getCategory())
                            .finePerDay(request.getFinePerDay())
                            .build();
                    return finePolicyRepository.save(newPolicy);
                });
    }
}

