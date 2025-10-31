package com.sad.coder.repository.projection;

public interface BookAvailabilitySummaryProjection {
    String getCategory();
    long getAvailable();
    long getTotal();
}
