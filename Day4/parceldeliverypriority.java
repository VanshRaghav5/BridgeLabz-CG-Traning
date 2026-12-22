package Day4;

import java.util.Scanner;

/*15. Parcel Delivery Priority Lane Score Assigner
Scenario
Before morning dispatch, supervisor Rakesh computes a simple numeric priority rating: fragile adds +40 points, perishable adds +50 points, express adds +30 points, and distance over 200 km adds +20 points. Ratings >= 80 label 'Tier-1 Urgent', 40-79 label 'Tier-2 Fast', and <40 label 'Tier-3 Standard'.
Evaluate a fragile, express, 250 km parcel (non-perishable) and print its score and label.
1. Additive Points: Fragile (+40), Perishable (+50), Express (+30), Distance > 200 km (+20).
2. Tiers: >=80 Urgent, >=40 Fast, <40 Standard.
Problem Requirement
Sum conditional priority points for a shipment and assign its urgency tier.
Sample Input
Fragile: Yes | Perishable: No | Express: Yes | Distance: 250 km
Sample Output
Priority Score: 90 | Tier: Tier-1 Urgent */
public class parceldeliverypriority {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            // 1. Read shipment attributes
            System.out.print("Fragile (Yes/No): ");
            boolean isFragile = sc.next().equalsIgnoreCase("yes");

            System.out.print("Perishable (Yes/No): ");
            boolean isPerishable = sc.next().equalsIgnoreCase("yes");

            System.out.print("Express (Yes/No): ");
            boolean isExpress = sc.next().equalsIgnoreCase("yes");

            System.out.print("Distance (km): ");
            double distance = sc.nextDouble();

            // 2. Calculate additive priority score
            int score = 0;
            if (isFragile) {
                score += 40;
            }
            if (isPerishable) {
                score += 50;
            }
            if (isExpress) {
                score += 30;
            }
            if (distance > 200) {
                score += 20;
            }

            // 3. Assign urgency tier based on total score
            String tier = (score >= 80) ? "Tier-1 Urgent"
                        : (score >= 40) ? "Tier-2 Fast"
                        : "Tier-3 Standard";

            // 4. Print the final priority score and tier
            System.out.printf("Priority Score: %d | Tier: %s%n", score, tier);
        }
    }
}