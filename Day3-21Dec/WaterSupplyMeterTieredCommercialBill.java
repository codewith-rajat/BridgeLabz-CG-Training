// 12. Water Supply Meter Tiered Commercial Bill
// Scenario
// CityWater bills shops in kiloliters: 0-20 kL @ Rs 15, 21-50 kL @ Rs 28, above 50 kL @ Rs 42. Shops using under 15 kL earn a Rs 100 conservation rebate; shops exceeding 60 kL pay a 12% water-stress levy on the usage charge.
// Calculate the bill for a restaurant consuming 65 kL for the current month.
// 1. Progressive Slabs: First 20 @ Rs 15, next 30 @ Rs 28, remainder @ Rs 42.
// 2. Rebate / Levy: Under 15 kL deducts Rs 100; above 60 kL adds 12% levy on usage charge.
// Problem Requirement
// Compute a commercial water bill across three progressive slabs plus rebate or high-usage levy.
// Sample Input


// Usage: 65 kL
// Sample Output



// Usage Charge: Rs 1770.00 | Levy (12%): Rs 212.40 | Total: Rs 1982.40


import java.util.Scanner;
public class WaterSupplyMeterTieredCommercialBill {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int usage = sc.nextInt();
        int original_usage = usage;
        double usage_charge = 0.0;
        int i = 0;
        while(usage>0){
            if(i==0){
                usage_charge += Math.min(usage,20) * 15;
                usage -= Math.min(usage,20);
            } else if(i==1){
                usage_charge += Math.min(usage,30) * 28;
                usage -= Math.min(usage,30);
            } else {
                usage_charge += usage * 42;
                usage = 0;
            }
            i++;
        }
        double levy = 0.0;
        double total = usage_charge;
        if(original_usage<15){
            double rebate = 100;
            total = Math.max(0,usage_charge - rebate);
        } else if(original_usage>60){
            levy = 0.12 * usage_charge;
            total += levy;
        }
        System.out.println("Usage Charge: Rs " + String.format("%.2f", usage_charge) + " | Levy (12%): Rs " + String.format("%.2f", levy) + " | Total: Rs " + String.format("%.2f", total));
    }
}