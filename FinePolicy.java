
package com.library;

public interface FinePolicy {

    double FINE_PER_DAY = 5.0;

    default double calculateFine(int lateDays) {

        if (lateDays < 0) {
            throw new IllegalArgumentException("Invalid late days!");
        }

        return lateDays * FINE_PER_DAY;
    }
}
