package JavaPart2;

import java.text.SimpleDateFormat;
import java.util.Calendar;

/**
 * CalendarClass
 * 
 * This program demonstrates the use of the Calendar class in Java to 
 * retrieve the current date and time. It also formats the retrieved date 
 * using SimpleDateFormat and extracts specific time components.
 * 
 * Author: Aashish
 * Date: 10-Apr-2025
 */

public class CalendarClass {

    public static void main(String[] args) {
        // Call the displayCalendar method to show formatted date and time
        displayCalendar();
    }

    /**
     * This method retrieves the current system date and time using Calendar.
     * It formats the date using SimpleDateFormat and extracts specific time components.
     */
    public static void displayCalendar() {

        // Create a Calendar instance representing the current date and time
        Calendar cal = Calendar.getInstance();

        // Print the default date and time format
        System.out.println("Current Date and Time: " + cal.getTime());

        // Define a date format pattern for month/day/year and hours/minutes/seconds
        SimpleDateFormat sdf = new SimpleDateFormat("M/dd/yyyy hh:mm:ss");

        // Print the formatted date
        System.out.println("Formatted Date & Time: " + sdf.format(cal.getTime()));

        // Extract and display the current hour using Calendar constants
        System.out.println("Current Hour: " + cal.get(Calendar.HOUR));
    }
}