// 13. Exact Change Coin & Note Minimum Breakdown
// Scenario
// At Central Metro Vending, customers insert large notes and expect exact change in the fewest Indian notes/coins from Rs 500, 200, 100, 50, 20, 10, 5, 2, and 1.
// Compute change owed when a passenger pays Rs 2000 for a Rs 637 ticket and display the count of each note and coin handed back.
// Change Owed: Paid amount minus ticket fare.
// Greedy Division: Divide and take remainder sequentially from Rs 500 down to Re 1.
// Problem Requirement
// Calculate exact change from Rs 2000 minus Rs 637 broken into standard Rupee denominations.
// Sample Input
// Paid: Rs 2000 | Ticket Fare: Rs 637
// Sample Output
// Change Owed: Rs 1363 500x2 | 200x1 | 100x1 | 50x1 | 10x1 | 2x1 | 1x1

import java.util.Scanner;
public class ExactChangeCoinAndNoteMinimumBreakdown {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int paid_amount = sc.nextInt();
        int ticket_fare = sc.nextInt();
        int change_owed = paid_amount - ticket_fare;
        int notes[] = {500, 200, 100, 50, 20, 10, 5, 2, 1};
        System.out.print("Change Owed: Rs " + change_owed + " ");
        int i = 0;
        while(change_owed>0 && i<notes.length){
            int count = change_owed / notes[i];
            if(count>0){
                System.out.print(notes[i] + "x" + count);
                change_owed = change_owed % notes[i];
                if(change_owed>0){
                    System.out.print(" | ");
                }
            }
            i++;
        }
    }
}