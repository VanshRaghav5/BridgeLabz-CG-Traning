package Day6;

import java.util.Arrays;
import java.util.Scanner;

/*22. Number Line Longest Consecutive Run Spotter
Scenario
Race coordinator Vikram receives mixed finish-badge numbers ([100, 4, 200, 1, 3, 2]) and looks for the length of the longest consecutive whole-number run (here 1, 2, 3, 4 gives length 4).
Sort or inspect neighbors in place and count consecutive +1 steps (ignoring duplicates) to print the longest run length.
1. Ignore Duplicates: Repeated equal values do not break or inflate a streak.
2. Output: Print longest consecutive whole-number sequence length.
Problem Requirement
Find the longest unbroken consecutive whole-number sequence length inside an unsorted list.
Sample Input


Badge Numbers: [100, 4, 200, 1, 3, 2]
Sample Output


Longest Consecutive Run Length: 4
 */
public class longestconsecutiverun {

    // Non-static method following camelCase naming convention
    public int findLongestConsecutiveRun(int[] badgeNumbers) {
        if (badgeNumbers == null || badgeNumbers.length == 0) {
            return 0;
        }

        Arrays.sort(badgeNumbers);

        int currentStreak = 1;
        int longestStreak = 1;

        for (int i = 1; i < badgeNumbers.length; i++) {
            if (badgeNumbers[i] == badgeNumbers[i - 1]) {
                // Ignore duplicates: neither break nor inflate the streak
                continue;
            } else if (badgeNumbers[i] == badgeNumbers[i - 1] + 1) {
                currentStreak++;
                longestStreak = Math.max(longestStreak, currentStreak);
            } else {
                currentStreak = 1;
            }
        }

        return longestStreak;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] badgeNumbers = new int[n];
        for (int i = 0; i < n; i++) {
            badgeNumbers[i] = sc.nextInt();
        }

        longestconsecutiverun spotter = new longestconsecutiverun();
        int result = spotter.findLongestConsecutiveRun(badgeNumbers);

        System.out.println("Longest Consecutive Run Length: " + result);
        sc.close();
    }
}