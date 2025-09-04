package com.tvseries.service;

import com.tvseries.model.SeriesModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Series {
    public static List<SeriesModel> seriesList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static void CaptureSeries() {
        System.out.println("CAPTURE A NEW SERIES");
        System.out.println("Enter the series id: ");
        String id = scanner.nextLine();
        System.out.println("Enter the series name: ");
        String name = scanner.nextLine();
        String age = getValidAgeRestriction("Enter the series age restriction: ");
        System.out.println("Enter the number of episodes: ");
        String episodes = scanner.nextLine();

        SeriesModel series = new SeriesModel();
        series.SeriesId = id;
        series.SeriesName = name;
        series.SeriesAgeRestriction = age;
        series.SeriesNumberOfEpisodes = episodes;
        seriesList.add(series);

        System.out.println("Series processed successfully!!!");
    }

    public static void SearchSeries() {
        System.out.println("Enter the series Id to search: ");
        String id = scanner.nextLine();
        SeriesModel found = findSeriesById(id);
        if (found == null) {
            System.out.println("Series with Series Id: " + id + " was not found!");
        } else {
            System.out.println("SERIES ID: " + found.SeriesId);
            System.out.println("SERIES NAME: " + found.SeriesName);
            System.out.println("SERIES AGE RESTRICTION: " + found.SeriesAgeRestriction);
            System.out.println("NUMBER OF EPISODES: " + found.SeriesNumberOfEpisodes);
        }
    }

    public static void UpdateSeries() {
        System.out.println("Enter the series Id to update: ");
        String id = scanner.nextLine();
        SeriesModel found = findSeriesById(id);
        if (found == null) {
            System.out.println("Series with Series Id: " + id + " was not found!");
        } else {
            System.out.println("Series Name: " + found.SeriesName);
            String newAge = getValidAgeRestriction("Enter the age restriction: ");
            found.SeriesAgeRestriction = newAge;
            System.out.println("Series update successful!!!");
        }
    }

    public static void DeleteSeries() {
        System.out.println("Enter the series id to delete: ");
        String id = scanner.nextLine();
        SeriesModel found = findSeriesById(id);
        if (found == null) {
            System.out.println("Series with Series Id: " + id + " was not found!");
        } else {
            System.out.println("Are you sure you want to delete series " + id + " from the system? Yes (y) to delete.");
            String confirm = scanner.nextLine();
            if (confirm.equalsIgnoreCase("y")) {
                seriesList.remove(found);
                System.out.println("Series with Series Id: " + id + " WAS deleted!");
            }
        }
    }

    public static void SeriesReport() {
        int count = 1;
        for (SeriesModel s : seriesList) {
            System.out.println("Series " + count);
            System.out.println("SERIES ID: " + s.SeriesId);
            System.out.println("SERIES NAME: " + s.SeriesName);
            System.out.println("SERIES AGE RESTRICTION: " + s.SeriesAgeRestriction);
            System.out.println("NUMBER OF EPISODES: " + s.SeriesNumberOfEpisodes);
            count++;
        }
    }

    public static void ExitSeriesApplication() {
        System.exit(0);
    }

    private static SeriesModel findSeriesById(String id) {
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equals(id)) {
                return s;
            }
        }
        return null;
    }

    private static String getValidAgeRestriction(String initialPrompt) {
        String prompt = initialPrompt;
        while (true) {
            System.out.println(prompt);
            String input = scanner.nextLine();
            if (isValidAge(input)) {
                return input;
            } else {
                System.out.println("You have entered an incorrect age restriction. A valid age restriction is between 2 and 18. Only numbers allowed to be supplied when entering an age restriction.");
                prompt = "Please re-enter the series age > ";
            }
        }
    }

    private static boolean isValidAge(String str) {
        try {
            int age = Integer.parseInt(str);
            return age >= 2 && age <= 18;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}