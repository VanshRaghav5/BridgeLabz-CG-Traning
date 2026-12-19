package Day2;
/*Hotel Room Tariff With Season, Weekend & Breakfast Rules
        Scenario
        At LakeView Resort, room types charge nightly base rates: 'S' Standard Rs 2500, 'D' Deluxe Rs 4000, and 'U' Suite Rs 7000. Peak-season bookings add 25% onto base, weekend nights add Rs 500 per night, and optional breakfast adds Rs 350 per night.
        Estimate the 3-night total bill for a Peak-season Weekend Deluxe room with breakfast.
        Base & Season: Apply 25% peak uplift directly onto the base nightly rate.
        Per-Night Extras: Add Rs 500 weekend fee and Rs 350 breakfast fee per night, then multiply by total nights.
        Problem Requirement
        Compute total multi-night hotel charges combining room tier, season uplift, weekend fee, and breakfast add-on.
        Sample Input
        Room: 'D' | Nights: 3 | Peak Season: Yes | Weekend: Yes | Breakfast: Yes
        Sample Output
        Nightly Rate : Rs 5850.00 3-Night Total: Rs 17550.00 */
import java.util.*;
public class hotelroomtariff {
    public static void main(String[] args){
        //initialize scanner for user input
        Scanner sc=new Scanner(System.in);
        //take user input
        System.out.println("Enter Room Type: ");
        char room=sc.next().charAt(0);
        System.out.println("Enter the number of nights: ");
        int nights=sc.nextInt();
        System.out.println("Peak Season : ");
        //take user input in string format as Yes or No
        String peak=sc.next();
        //convert User input from Yes or No into boolean true and false
        boolean peakseason=peak.equalsIgnoreCase("yes");

        System.out.println("Weekend Stay : ");
        String weekend=sc.next();
        boolean weekendstay=weekend.equalsIgnoreCase("yes");

        System.out.println("Breakfast Included : ");
        String breakfast=sc.next();
        boolean breakfastinclude=breakfast.equalsIgnoreCase("yes");

        double basecharge=0;
//Check for room type and initialize basecharge firstly
// check room type and peak season, weekend and breakfast seperately to avoid duplication of if else statements
        if(room=='S'){
            basecharge=2500;
            
        }
        else if(room=='D'){
            basecharge=4000;
            
        }
        else if(room=='U'){
            basecharge=7000;
            
        }
    //initialize your base charge as night charge
        double nightlycharge=basecharge;
    //then check for peak season, weekend, and breakfast 
        if(peakseason){
            nightlycharge*=1.25;
        }
        if(weekendstay){
            nightlycharge+=500;
        }
        if(breakfastinclude){
            nightlycharge+=350;
        }
        double totalcharge=nightlycharge*nights;
        System.out.printf("Nightly rate : Rs %.2f%n %d-Night Total: Rs %.2f%n", nightlycharge,nights,totalcharge);
    }
}
