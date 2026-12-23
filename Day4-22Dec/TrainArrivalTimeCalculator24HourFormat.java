// 14. Train Arrival 24-Hour Time Addition With Day Wrap
// Scenario
// Station announcer Meera adds a train's travel duration (in minutes) onto its departure time (24-hour HH and MM) to announce the exact arrival clock time and note how many days later it arrives.
// Starting at 22:45 with a 195-minute journey, compute exact arrival day offset and HH:MM.
// 1. Convert to Total Minutes: (hour * 60 + minute) + duration.
// 2. Wrap Days: Days ahead = total / 1440; remaining minutes split back into HH and MM.
// Problem Requirement
// Add travel minutes onto a 24-hour departure time and compute arrival time and day rollover.
// Sample Input


// Departure: 22:45 | Travel Duration: 195 minutes
// Sample Output


// Arrival Time: 02:00 (+1 day)

import java.util.*;
public class TrainArrivalTimeCalculator24HourFormat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String departureTime = sc.nextLine();
        int travelDuration = sc.nextInt();
        int hour = Integer.parseInt(departureTime.substring(0, 2));
        int minute = Integer.parseInt(departureTime.substring(3, 5));
        int total = (hour * 60 + minute) + travelDuration;
        int daysAhead = total / 1440;
        int arrivalHour = (total % 1440) / 60;
        int arrivalMinute = (total % 1440) % 60;
        String arrivalTime = String.format("%02d:%02d", arrivalHour, arrivalMinute);
        String dayOffset = daysAhead > 0 ? " (+ " + daysAhead + " day" + (daysAhead > 1 ? "s" : "") + ")" : "";
        System.out.println("Arrival Time: " + arrivalTime + dayOffset);
    }
}