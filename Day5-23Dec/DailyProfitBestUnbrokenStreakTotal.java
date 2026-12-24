// 20. Daily Profit Best Unbroken Streak Total
// Scenario
// Shop owner Harish records daily net profit/loss across 8 bumpy days: [-2, 1, -3, 4, -1, 2, 1, -5] hundreds. He wants to know the highest combined total earned across any single unbroken run of consecutive days.
// Track current streak sum resetting to current day whenever adding yesterday makes things worse, keeping the all-time best streak seen.
// 1. Extend or Restart: Choose max(current day alone, running streak + current day).
// 2. Peak Total: Save and print the maximum unbroken streak total.
// Problem Requirement
// Find the largest sum earned across any contiguous stretch of daily profit/loss entries.
// Sample Input


// Daily Profit/Loss: [-2, 1, -3, 4, -1, 2, 1, -5]
// Sample Output


// Best Unbroken Streak Total: 6


import java.util.*;
public class DailyProfitBestUnbrokenStreakTotal {
    public void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int maxStreak = solve(arr,n);
        System.out.println("Best Unbroken Streak Total: " + maxStreak);
    }
    public int solve(int arr[],int n){
        int sum = 0, maxsum = Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            sum += arr[i];
            maxsum = Math.max(maxsum,sum);
            if(sum<0) sum = 0;
        }
        return maxsum;
    }
}