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
        //Take user input values
        char Zone=sc.next().charAt(0);

        double Weight=sc.nextDouble();

        String Hazard=sc.next();
        //convert String Yes and No into Boolean true and false
        boolean Hazardous=Hazard.equalsIgnoreCase("yes");

        String p=sc.next();
        boolean Priority=p.equalsIgnoreCase("yes");
        //check for zone and their rates using ternery operator
        double rate=(Zone=='N')?12:(Zone=='S')?15:(Zone=='E')?18:(Zone=='W')?14:0;
        //calculate basecharge by multiplying weight of cargo with zone rate
        double basecharge=Weight*rate;
        //add surcharge of 10% if weight of cargo exceeds 50 otherwise no surcharge
        double surcharge= Weight>50?basecharge*0.1:0;
        //add hazardous charge is the cargo being shipped is hazardous then add 500 for it
        double hazardous= Hazardous?500:0;
        //calculate total charge
        double total=basecharge+surcharge+hazardous;
        // check if the cargo needs to be sent in priority basis if yes then add priority charge of by multiplying total charge with 1.25
        double priority=Priority?total*1.25:total;
        System.out.println("Zone Base Charge: "+ "Rs "+ basecharge);
        System.out.println("Heavy Fee: "+ "Rs "+ surcharge);
        System.out.println("Hazard Escort Fee: "+ "Rs "+ hazardous);
        System.out.println("Priority Total: "+ "Rs "+ priority);
    }
}
