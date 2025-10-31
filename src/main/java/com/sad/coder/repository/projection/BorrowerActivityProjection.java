package com.sad.coder.repository.projection;

import java.util.UUID;

public interface BorrowerActivityProjection {
    UUID getBorrowerId();
    String getName();
    Long getTotalBorrowed();
    Long getOverdueCount();
    Double getTotalFines();
}
