package Day1;
/*Clock Angle Between Hour and Minute Hands
        Scenario
        At Heritage Clockmakers, apprentice Karan checks the accuracy of large lobby analog clocks by calculating the smaller angle in degrees between the hour hand and the minute hand at any given time (such as 3:30).
        Remember the minute hand moves 6 degrees per minute, while the hour hand moves 30 degrees per hour plus 0.5 degrees per minute. Report the smaller angle (0 to 180 degrees).
        Hand Positions: Hour angle = (hour % 12) * 30 + minute * 0.5; minute angle = minute * 6.
        Smaller Angle: Absolute difference between hands, subtracting from 360 if above 180.
        Problem Requirement
        Compute the smaller angle in degrees between the hour and minute hands for a given hour and minute.
        Sample Input
        Time: 3:30
        Sample Output
        Smaller Hand Angle at 3:30 -> 75.0 degrees */
import java.util.*;
        public class clockangle {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        //take use inputs for time in H:MM format
        System.out.println("Enter Time (H:MM): ");
        //split the time using .split on ':'
        String[] time=sc.next().split(":");
        //store hour into one variable 
        int hour=Integer.parseInt(time[0]);
        //store minute into second vairable
        int minute=Integer.parseInt(time[1]);
        //calculate hour angle by (hour % 12) * 30 + minute * 0.5 
        double hourangle=(hour%12)*30+minute*0.5;
        //calculate minute angle by doing minute * 6
        double minuteangle=minute*6;
        // calculate smaller angle by finding absolute value of the difference of hour angle and minute angle
        double smallerangle=Math.abs(hourangle-minuteangle);
        //check if smaller angle is greater than 180 or less than 
        if(smallerangle>180){
            //subtract smaller angle from 360 if it is greater than 180 
            smallerangle=360-smallerangle;
        }
        System.out.printf("Smaller Hand Angle at %d:%02d -> %.1f degrees%n", hour,minute,smallerangle);
    }
}
