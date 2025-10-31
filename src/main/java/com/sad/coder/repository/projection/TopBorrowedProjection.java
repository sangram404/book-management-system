package com.sad.coder.repository.projection;

import java.util.UUID;

public interface TopBorrowedProjection {
    UUID getBookId();
    String getTitle();
    Long getBorrowCount();
}

