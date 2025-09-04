package com.tvseries.test;

import com.tvseries.model.SeriesModel;
import com.tvseries.service.Series;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TestSearchSeries {
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    public void setUp() {
        System.setOut(new PrintStream(outContent));
        Series.seriesList.clear();
        SeriesModel series = new SeriesModel();
        series.SeriesId = "101";
        series.SeriesName = "Extreme Sports";
        series.SeriesAgeRestriction = "12";
        series.SeriesNumberOfEpisodes = "10";
        Series.seriesList.add(series);
    }

    @AfterEach
    public void tearDown() {
        System.setOut(originalOut);
        Series.seriesList.clear();
    }

    @Test
    public void TestSearchSeries() {
        String input = "101\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        Series.SearchSeries();
        String output = outContent.toString();
        assertTrue(output.contains("SERIES ID: 101") && output.contains("SERIES NAME: Extreme Sports"));
    }
}