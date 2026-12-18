// 3. Calendar Next-Day Date Rollover Calculator
// Scenario
// Before sending scheduled reminder letters at Meridian Bank, clerk Vikram checks what tomorrow's exact calendar date will be from any given day, month, and year—correctly rolling over 30-day months, 31-day months, leap-year February (29 days vs 28 days), and December 31 into January 1 of the next year.
// Compute tomorrow's exact date starting from 28-02-2024 and verify it rolls smoothly to 29-02-2024.
// Month Length Rule: Handle 31-day months, 30-day months, and leap-aware February.
// Year Rollover: December 31 moves to 01-01 of (year + 1).
// Problem Requirement
// Calculate the exact next calendar date accounting for month lengths, leap years, and year rollover.
// Sample Input
// Current Date: 28-02-2024
// Sample Output
// Next Date: 29-02-2024

public class NextDateCalculator{
    public static void main(String[] args) {
        int day = 28;
        int month = 02;
        int year = 2024;

        int daysInMonth;

        // Find days in the current month
        if (month == 2) {

            // Check leap year
            if (year % 400 == 0 ||
                (year % 4 == 0 && year % 100 != 0)) {
                daysInMonth = 29;
            } else {
                daysInMonth = 28;
            }

        } else if (month == 4 || month == 6 ||
                   month == 9 || month == 11) {

            daysInMonth = 30;

        } else {

            daysInMonth = 31;
        }

        // Calculate next date
        if (day < daysInMonth) {

            day++;

        } else {

            day = 1;

            if (month == 12) {
                month = 1;
                year++;
            } else {
                month++;
            }
        }

        // Print next date
        System.out.printf("Next Date: %02d-%02d-%04d",day, month, year);
    }
}