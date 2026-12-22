package Day4;

import java.util.Scanner;

/*14. Train Arrival 24-Hour Time Addition With Day Wrap
Scenario
Station announcer Meera adds a train's travel duration (in minutes) onto its departure time (24-hour HH and MM) to announce the exact arrival clock time and note how many days later it arrives.
Starting at 22:45 with a 195-minute journey, compute exact arrival day offset and HH:MM.
1. Convert to Total Minutes: (hour * 60 + minute) + duration.
2. Wrap Days: Days ahead = total / 1440; remaining minutes split back into HH and MM.
Problem Requirement
Add travel minutes onto a 24-hour departure time and compute arrival time and day rollover.
Sample Input
Departure: 22:45 | Travel Duration: 195 minutes
Sample Output
Arrival Time: 02:00 (+1 day) */
public class trainarrivaltimeaddition {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            // 1. Read departure hour, departure minute, and travel duration in minutes
            System.out.print("Enter departure hour (0-23): ");
            int hour = sc.nextInt();

            System.out.print("Enter departure minute (0-59): ");
            int minute = sc.nextInt();

            System.out.print("Enter travel duration (minutes): ");
            int duration = sc.nextInt();

            // 2. Convert everything into total minutes from midnight
            int totalMinutes = (hour * 60 + minute) + duration;

            // 3. Calculate how many full days ahead (1440 minutes in a day)
            int daysAhead = totalMinutes / 1440;

            // 4. Find the remaining minutes within the arrival day
            int remainingMinutes = totalMinutes % 1440;

            // 5. Split remaining minutes back into 24-hour HH and MM
            int arrivalHour = remainingMinutes / 60;
            int arrivalMinute = remainingMinutes % 60;

            // 6. Format and display the arrival time with day wrap
            // %02d ensures single digits get a leading zero (e.g., 2 becomes 02, 0 becomes 00)
            String dayLabel = (daysAhead == 1) ? "day" : "days";
            System.out.printf("Arrival Time: %02d:%02d (+%d %s)%n",
                    arrivalHour, arrivalMinute, daysAhead, dayLabel);
        }
    }
}