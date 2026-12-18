package Day1;
/*Freight Cargo Multi-Zone Distance and Hazard Tariff
        Scenario
        At Continental Haulage, dispatchers price shipments using destination zone ('N' = North Rs 12/kg, 'S' = South Rs 15/kg, 'E' = East Rs 18/kg, 'W' = West Rs 14/kg). Shipments weighing over 50 kg carry a 10% heavy-load handling fee, and hazardous cargo adds a flat Rs 500.00 safety escort surcharge. Finally, priority overnight service multiplies the combined charge by 1.25.
        Calculate the full tariff for a 60 kg hazardous priority shipment heading to Zone 'E'.
        Zone Base: Multiply weight by zone rate (N:12, S:15, E:18, W:14).
        Surcharges: Add 10% of base if weight > 50 kg, then add Rs 500.00 if hazardous.
        Priority Multiplier: Multiply combined total by 1.25 when overnight priority is selected.
        Problem Requirement
        Compute total freight charge combining zone rate, heavy-load fee, hazard escort fee, and priority multiplier.
        Sample Input
        Zone: 'E' | Weight: 60 kg | Hazardous: Yes | Priority: Yes
        Sample Output
        Zone Base Charge  : Rs 1080.00 Heavy Fee (10%)   : Rs 108.00 Hazard Escort Fee : Rs 500.00 Priority Total    : Rs 2110.00 */
import java.util.*;
public class cargotariff {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        /*String Zone=sc.nextLine();
        double Weight=sc.nextDouble();
        String Hazardous=sc.nextLine();
        String Priority=sc.nextLine();*/
        char Zone='E';
        double Weight=60;
        Boolean Hazardous=true;
        Boolean Priority=true;  
        double rate=0;
        if(Zone=='N'){
            rate=12;
        }
        else if(Zone=='S'){
            rate=15;
        }
        else if(Zone=='E'){
            rate=18;
        }
        else if(Zone=='W'){
            rate=14;
        }
        double basecharge=Weight*rate;
        double surcharge= Weight>50?basecharge*0.1:0;
        double hazardous= Hazardous?500:0;
        double total=basecharge+surcharge+hazardous;
        double priority=Priority?total*1.25:total;
        System.out.println("Zone Base Charge: "+ "Rs "+ basecharge);
        System.out.println("Heavy Fee: "+ "Rs "+ surcharge);
        System.out.println("Hazard Escort Fee: "+ "Rs "+ hazardous);
        System.out.println("Priority Total: "+ "Rs "+ priority);
    }
}
