package com.tvseries.test;

import com.tvseries.service.Series;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TestSeriesAgeRestriction_AgeValid {
    @Test
    public void TestSeriesAgeRestriction_AgeValid() {
        String result = Series.getValidAgeRestriction("Enter the series age restriction: ");
        assertTrue(Integer.parseInt(result) >= 2 && Integer.parseInt(result) <= 18);
    }
}