package com.sad.coder.mapper;

import com.sad.coder.dto.BorrowerDto;
import com.sad.coder.entity.Borrower;

public final class BorrowerMapper {
    public static BorrowerDto toDto(Borrower b) {
        if (b == null) return null;
        return BorrowerDto.builder()
                .id(b.getId())
                .name(b.getName())
                .email(b.getEmail())
                .membershipType(b.getMembershipType().name())
                .maxBorrowLimit(b.getMaxBorrowLimit())
                .build();
    }
}
