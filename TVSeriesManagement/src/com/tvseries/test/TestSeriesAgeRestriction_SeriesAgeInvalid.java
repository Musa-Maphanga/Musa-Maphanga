package com.tvseries.test;

import com.tvseries.service.Series;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TestSeriesAgeRestriction_SeriesAgeInvalid {
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @Test
    public void TestSeriesAgeRestriction_SeriesAgeInvalid() {
        System.setOut(new PrintStream(outContent));
        String input = "1\n19\n5\n"; // Invalid (1), Invalid (19), Valid (5)
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        String result = Series.getValidAgeRestriction("Enter the series age restriction: ");
        String output = outContent.toString();
        assertTrue(output.contains("incorrect age restriction"));
        assertTrue(Integer.parseInt(result) >= 2 && Integer.parseInt(result) <= 18);
    }
}