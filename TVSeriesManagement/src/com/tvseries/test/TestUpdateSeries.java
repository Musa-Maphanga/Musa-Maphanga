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

public class TestUpdateSeries {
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
    }

    @Test
    public void TestUpdateSeries() {
        String input = "101\n15\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        Series.UpdateSeries();
        String output = outContent.toString();
        assertTrue(output.contains("Series update successful!!!"));
        SeriesModel updated = Series.seriesList.get(0);
        assertTrue(updated.SeriesAgeRestriction.equals("15"));
    }
}