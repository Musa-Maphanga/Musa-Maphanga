package com.tvseries;

import com.tvseries.service.Series;

public class Main 
{
    public static void main(String[] args) {
        System.out.println("LATEST SERIES - 2025");
        while (true) {
            System.out.println("Enter (1) to launch menu or any other key to exit");
            String launch = Series.scanner.nextLine();
            if (!launch.equals("1")) {
                break;
            }
            System.out.println("Please select one of the following menu items:");
            System.out.println("(1) Capture a new series.");
            System.out.println("(2) Search for a series.");
            System.out.println("(3) Update series age restriction.");
            System.out.println("(4) Delete a series.");
            System.out.println("(5) Print series report - 2025");
            System.out.println("(6) Exit Application.");
            String choiceStr = Series.scanner.nextLine();
            int choice;
            try {
                choice = Integer.parseInt(choiceStr);
            } catch (NumberFormatException e) {
                continue;
            }
            switch (choice) {
                case 1:
                    Series.CaptureSeries();
                    break;
                case 2:
                    Series.SearchSeries();
                    break;
                case 3:
                    Series.UpdateSeries();
                    break;
                case 4:
                    Series.DeleteSeries();
                    break;
                case 5:
                    Series.SeriesReport();
                    break;
                case 6:
                    Series.ExitSeriesApplication();
                    break;
                default:
                    break;
            }
        }
    }
}