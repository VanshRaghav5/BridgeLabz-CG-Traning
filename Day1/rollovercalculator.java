package Day1;
/*Calendar Next-Day Date Rollover Calculator
        Scenario
        Before sending scheduled reminder letters at Meridian Bank, clerk Vikram checks what tomorrow's exact calendar date will be from any given day, month, and year—correctly rolling over 30-day months, 31-day months, leap-year February (29 days vs 28 days), and December 31 into January 1 of the next year.
        Compute tomorrow's exact date starting from 28-02-2024 and verify it rolls smoothly to 29-02-2024.
        Month Length Rule: Handle 31-day months, 30-day months, and leap-aware February.
        Year Rollover: December 31 moves to 01-01 of (year + 1).
        Problem Requirement
        Calculate the exact next calendar date accounting for month lengths, leap years, and year rollover.
        Sample Input
        Current Date: 28-02-2024
        Sample Output
        Next Date: 29-02-2024 */
import java.util.*;
public class rollovercalculator {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        //take date as input in format DD-MM-YYYY
        System.out.println("Enter Date (DD-MM-YYYY): ");
        //use .split function to split date into DD , MM , YYYY
        String[] date=sc.next().split("-");
        //Store all three in different variable
        int day=Integer.parseInt(date[0]);
        int month=Integer.parseInt(date[1]);
        int year=Integer.parseInt(date[2]);
        //check if the year is leap year or not and store it in a boolean value 
        boolean leapyear=(year %4==0 && year%100!=0)&&(year%400==0);
        //handle both types of months 31 days month and 30 days month and also handle leap year for month 2(feburary)
        int maxdays=(month==4||month==6||month==9||month==11)?30:(month==2)?(leapyear?29:28):31; 
        day++;
        //if day input by user is greater than total number of days in month then rollover to next month and convert day in 1
        if(day>maxdays){
            day=1;
            month++;
        //if user input month is greater than 12 then rollover to next year and convert month into 1
         if(month >12){
            month=1;
            year++;
         }
    }
    System.out.printf("Next Date: %02d-%02d-%d%n", day, month, year);
    }
}
