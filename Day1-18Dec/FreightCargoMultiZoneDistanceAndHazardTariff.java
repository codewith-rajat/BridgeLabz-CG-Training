// 2. Scenario
// At Continental Haulage, dispatchers price shipments using destination zone ('N' = North Rs 12/kg, 'S' = South Rs 15/kg, 'E' = East Rs 18/kg, 'W' = West Rs 14/kg). Shipments weighing over 50 kg carry a 10% heavy-load handling fee, and hazardous cargo adds a flat Rs 500.00 safety escort surcharge. Finally, priority overnight service multiplies the combined charge by 1.25.
// Calculate the full tariff for a 60 kg hazardous priority shipment heading to Zone 'E'.
// Zone Base: Multiply weight by zone rate (N:12, S:15, E:18, W:14).
// Surcharges: Add 10% of base if weight > 50 kg, then add Rs 500.00 if hazardous.
// Priority Multiplier: Multiply combined total by 1.25 when overnight priority is selected.
// Problem Requirement
// Compute total freight charge combining zone rate, heavy-load fee, hazard escort fee, and priority multiplier.
// Sample Input
// Zone: 'E' | Weight: 60 kg | Hazardous: Yes | Priority: Yes
// Sample Output
// Zone Base Charge  : Rs 1080.00 Heavy Fee (10%)   : Rs 108.00 Hazard Escort Fee : Rs 500.00 Priority Total    : Rs 2110.00

import java.util.*;
public class FreightCargoMultiZoneDistanceAndHazardTariff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char zone = sc.next().charAt(0);
        int weight = sc.nextInt();
        String hazardous = sc.next();
        String priority = sc.next();
        double zone_base_charge = 0.0, heavy_fee = 0.0, hazard_fee = 0.0, priority_total = 0.0;
        if(zone == 'N') {
            zone_base_charge = weight * 12;
        } else if(zone == 'S') {
            zone_base_charge = weight * 15;
        } else if(zone == 'E') {
            zone_base_charge = weight * 18;
        } else if(zone == 'W') {
            zone_base_charge = weight * 14;
        }
        if(weight > 50) {
            heavy_fee = 0.1 * zone_base_charge;
        }
        if(hazardous.equals("Yes")) {
            hazard_fee = 500.0;
        }
        if(priority.equals("Yes")) {
            priority_total = (zone_base_charge + heavy_fee + hazard_fee) * 1.25;
        } else {
            priority_total = zone_base_charge + heavy_fee + hazard_fee;
        }
        System.out.println("Zone Base Charge  : Rs " + String.format("%.2f", zone_base_charge));
        System.out.println("Heavy Fee (10%)   : Rs " + String.format("%.2f", heavy_fee));
        System.out.println("Hazard Escort Fee : Rs " + String.format("%.2f", hazard_fee));
        System.out.println("Priority Total    : Rs " + String.format("%.2f", priority_total));
    }
}