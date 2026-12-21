// 9. Smart Thermostat Seasonal Energy Mode Selector
// Scenario
// At GreenTower Offices, the facility panel selects an air-conditioning mode from season ('S' Summer, 'W' Winter) and current room temperature in Celsius. In Summer: >28 C triggers 'High Cool', 23-28 C triggers 'Eco Cool', <23 C triggers 'Fan Only'. In Winter: <16 C triggers 'High Heat', 16-22 C triggers 'Eco Heat', >22 C triggers 'Fan Only'.
// Determine the active mode for Summer at 26 C and display recommended target temperature.
// Season Choice: Branch cleanly on 'S' vs 'W'.
// Temp Thresholds: Apply matching cooling/heating bands and display active mode.
// Problem Requirement
// Select the thermostat operating mode from season letter and indoor temperature.
// Sample Input
// Season: 'S' (Summer) | Room Temp: 26 C
// Sample Output
// Season: Summer | Temp: 26 C -> Mode: Eco Cool

import java.util.Scanner;
public class SmartThermostatSeasonalEnergyModeSelector{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        char season = sc.next().charAt(0);
        int room_temp = sc.nextInt();
        if(season == 'S'){
            if(room_temp > 28){
                System.out.println("Season: Summer | Temp: " + room_temp + " C -> Mode: High Cool");
            } else if(room_temp >= 23 && room_temp <= 28){
                System.out.println("Season: Summer | Temp: " + room_temp + " C -> Mode: Eco Cool");
            } else {
                System.out.println("Season: Summer | Temp: " + room_temp + " C -> Mode: Fan Only");
            }
        } else if(season == 'W'){
            if(room_temp < 16){
                System.out.println("Season: Winter | Temp: " + room_temp + " C -> Mode: High Heat");
            } else if(room_temp >= 16 && room_temp <= 22){
                System.out.println("Season: Winter | Temp: " + room_temp + " C -> Mode: Eco Heat");
            } else {
                System.out.println("Season: Winter | Temp: " + room_temp + " C -> Mode: Fan Only");
            }
        } else {
            System.out.println("Invalid season input.");
        }
    }
}