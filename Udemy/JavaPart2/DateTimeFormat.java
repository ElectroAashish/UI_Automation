package JavaPart2;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * DateTimeFormat Class
 * 
 * This program demonstrates how to retrieve and format the current date and time in Java.
 * It uses the SimpleDateFormat class to format the date into multiple patterns.
 * 
 * Author: Aashish
 * Date: 10-Apr-2025
 */

public class DateTimeFormat {

    public static void main(String[] args) {
        // Call the Date method to display formatted date and time
        displayDate();
    }

    /**
     * This method retrieves the current system date and formats it into different patterns.
     * - Displays the default date format using toString()
     * - Formats the date as M/dd/yyyy
     * - Formats the date as M/dd/yyyy hh/mm/ss
     */
    public static void displayDate() {

        // Create a Date object to retrieve the current date and time
        Date d = new Date();

        // Display the default date format
        System.out.println("Default Date Format: " + d.toString());

        // Define a date format (Month/day/year)
        SimpleDateFormat sdf = new SimpleDateFormat("M/dd/yyyy");

        // Define another format including hours, minutes, and seconds
        SimpleDateFormat sdf1 = new SimpleDateFormat("M/dd/yyyy hh/mm/ss");

        // Print the formatted date according to the specified patterns
        System.out.println("Formatted Date (M/dd/yyyy): " + sdf.format(d));
        System.out.println("Formatted Date with Time (M/dd/yyyy hh/mm/ss): " + sdf1.format(d));
    }
}