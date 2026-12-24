package Day6;
/*19. Daily Profit Best Unbroken Streak Total
Scenario
Shop owner Harish records daily net profit/loss across 8 bumpy days: [-2, 1, -3, 4, -1, 2, 1, -5] hundreds. He wants to know the highest combined total earned across any single unbroken run of consecutive days.
Track curre nt streak sum resetting to current day whenever adding yesterday makes things worse, keeping the all-time best streak seen.
1. Extend or Restart: Choose max(current day alone, running streak + current day).
2. Peak Total: Save and print the maximum unbroken streak total.
Problem Requirement
Find the largest sum earned across any contiguous stretch of daily profit/loss entries.
Sample Input


Daily Profit/Loss: [-2, 1, -3, 4, -1, 2, 1, -5]
Sample Output


Best Unbroken Streak Total: 6
 */
import java.util.*;
    public class unbrokenstreaktotal {

        // Non-static method following camelCase naming convention
        public int findBestStreakTotal(int[] dailyProfits) {
            // Input validation to prevent out-of-bounds errors on empty input
            if (dailyProfits == null || dailyProfits.length == 0) {
                throw new IllegalArgumentException("Daily profit array must contain at least one entry.");
            }

            // Initialize with the first day to handle all-negative profit lists accurately
            int currentStreak = dailyProfits[0];
            int bestStreak = dailyProfits[0];

            // Start from index 1 since index 0 is already processed
            for (int i = 1; i < dailyProfits.length; i++) {
                // 1. Extend or Restart: choose today alone vs. extending the running streak
                currentStreak = Math.max(dailyProfits[i], currentStreak + dailyProfits[i]);

                // 2. Peak Total: update the all-time best unbroken streak
                bestStreak = Math.max(bestStreak, currentStreak);
            }

            return bestStreak;
        }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int n = sc.nextInt();
            int[] dailyProfits = new int[n];
            for (int i = 0; i < n; i++) {
                dailyProfits[i] = sc.nextInt();
            }

            unbrokenstreaktotal tracker = new unbrokenstreaktotal();
            int bestTotal = tracker.findBestStreakTotal(dailyProfits);

            System.out.println("Best Unbroken Streak Total: " + bestTotal);
            sc.close();
        }
}