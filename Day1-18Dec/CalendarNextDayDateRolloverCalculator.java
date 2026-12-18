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

import java.util.*;
public class CalendarNextDayDateRolloverCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String currentDate = sc.next();
        int date = Integer.parseInt(currentDate.substring(0, 2));
        int month = Integer.parseInt(currentDate.substring(3, 5));      
        int year = Integer.parseInt(currentDate.substring(6, 10));
        if(month!=2 && month!=12){
            if(month%2==1){
                if(date==31){
                    date=1;
                    month++;
                }else{
                    date++;
                }
            }else{
                if(date==30){
                    date=1;
                    month++;
                }else{
                    date++;
                }
            }
        } else if(month==2){
            if(year%4==0 && year%100!=0 || year%400==0){
                if(date==29){
                    date=1;
                    month++;
                }else{
                    date++;
                }
            }else{
                if(date==28){
                    date=1;
                    month++;
                }else{
                    date++;
                }
            }
        } else if(month==12){
            if(date==31){
                date=1;
                month=1;
                year++;
            }else{
                date++;
            }
        }
        System.out.println("Next Date: " +  String.format("%02d-%02d-%04d", date, month, year));
    }
}