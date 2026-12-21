package Day3;
/*9. Smart Thermostat Seasonal Energy Mode Selector
Scenario
At GreenTower Offices, the facility panel selects an air-conditioning mode from season ('S' Summer, 'W' Winter) and current room temperature in Celsius. In Summer: >28 C triggers 'High Cool', 23-28 C triggers 'Eco Cool', <23 C triggers 'Fan Only'. In Winter: <16 C triggers 'High Heat', 16-22 C triggers 'Eco Heat', >22 C triggers 'Fan Only'.
Determine the active mode for Summer at 26 C and display recommended target temperature.
Season Choice: Branch cleanly on 'S' vs 'W'.
Temp Thresholds: Apply matching cooling/heating bands and display active mode.
Problem Requirement
Select the thermostat operating mode from season letter and indoor temperature.
Sample Input
Season: 'S' (Summer) | Room Temp: 26 C
Sample Output
Season: Summer | Temp: 26 C -> Mode: Eco Cool */
import java.util.*;
public class energymodeselector {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        //take user input
        System.out.println("Enter the Season: ");
        char season=Character.toUpperCase(sc.next().charAt(0));  //converting lowercase letters into uppercase and taking input for summer and winter
        System.out.println("Enter the temperature: ");
        int temp=sc.nextInt();
        String mode;
        if(season=='S'){
            mode=temp>28?"High Cool":temp>=23?"Eco Cool":"Fan Only";  //use ternery to check for temperature based on given conditions
            System.out.println("Season: Summer | Temp: "+temp+" C -> Mode: "+mode);
        }
        else if(season=='W'){
            mode=temp<16?"High Heat":temp<22?"Eco Heat":"Fan Only";
            System.out.println("Season: Winter | Temp: "+temp+" C -> Mode: "+mode);
        }
    }
}
