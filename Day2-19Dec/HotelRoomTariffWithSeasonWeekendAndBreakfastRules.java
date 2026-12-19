// 7. Hotel Room Tariff With Season, Weekend & Breakfast Rules
// Scenario
// At LakeView Resort, room types charge nightly base rates: 'S' Standard Rs 2500, 'D' Deluxe Rs 4000, and 'U' Suite Rs 7000. Peak-season bookings add 25% onto base, weekend nights add Rs 500 per night, and optional breakfast adds Rs 350 per night.
// Estimate the 3-night total bill for a Peak-season Weekend Deluxe room with breakfast.
// 1. Base & Season: Apply 25% peak uplift directly onto the base nightly rate.
// 2. Per-Night Extras: Add Rs 500 weekend fee and Rs 350 breakfast fee per night, then multiply by total nights.
// Problem Requirement
// Compute total multi-night hotel charges combining room tier, season uplift, weekend fee, and breakfast add-on.
// Sample Input


// Room: 'D' | Nights: 3 | Peak Season: Yes | Weekend: Yes | Breakfast: Yes
// Sample Output


// Nightly Rate : Rs 5850.003-Night Total: Rs 17550.00

import java.util.*;
public class HotelRoomTariffWithSeasonWeekendAndBreakfastRules {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        char roomType = sc.next().charAt(0);
        int nights = sc.nextInt();
        boolean isPeakSeason = sc.next().equals("Yes");
        boolean isWeekend = sc.next().equals("Yes");
        boolean isBreakfast = sc.next().equals("Yes");
        double baseRate = 0;
        if(roomType == 'S') {
            baseRate = 2500;
        } else if (roomType == 'D') {
            baseRate = 4000;
        } else if (roomType == 'U') {
            baseRate = 7000;
        }
        if(isPeakSeason) {
            baseRate *= 1.25;
        }
        double nightlyRate = baseRate + (isWeekend ? 500 : 0) + (isBreakfast ? 350 : 0);
        double total = nightlyRate * nights;
        System.out.printf("Nightly Rate : Rs %.2f", nightlyRate);
        System.out.printf("-Night ");
        System.out.printf("Total: Rs %.2f\n", total);
    }
}