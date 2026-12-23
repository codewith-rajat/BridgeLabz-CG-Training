// 18. Terrain Map Saddle-Point Lookout Spotter
// Scenario
// Hiker Arjun searches a 3-by-3 elevation grid ([[3,7,8],[9,11,13],[15,16,17]]) for a special saddle lookout—a point that is strictly the lowest elevation in its own row AND simultaneously the highest elevation in its own column.
// Check each row's minimum value and verify whether that exact cell is also the maximum in its column.
// 1. Dual Condition: Cell must be minimum in its row and maximum in its column.
// 2. Output: Print the value and 1-based row/column position.
// Problem Requirement
// Find the saddle point (row minimum and column maximum) inside a 3-by-3 elevation grid.
// Sample Input


// Grid: [[3, 7, 8], [9, 11, 13], [15, 16, 17]]
// Sample Output



// Saddle Point: 15 at (Row 3, Col 1)

import java.util.*;
public class TerrainMapSaddlePointLookoutSpotter{
    public void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[][] = new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                arr[i][j] = sc.nextInt();
            }
        }
        int idx[] = solve(arr,n);
        if(idx[0]!=-1){
            System.out.println("Saddle Point: " + idx[0] + " at (Row " + idx[1] + ", Col " + idx[2] + ")");
        } else {
            System.out.println("No Saddle Point Found");
        }
    }
    public int[] solve(int arr[][],int n){
        for(int i=0;i<n;i++){
            int min = arr[i][0];
            int col = 0;
            for(int j=1;j<n;j++){
                if(arr[i][j]<min){
                    min = arr[i][j];
                    col = j;
                }
            }
            boolean found = true;
            for(int k=0;k<n;k++){
                if(arr[k][col]>min) {
                    found = false;
                    break;
                }
            }
            if(found){
                return new int[]{min,i+1,col+1};
            }
        }
        return new int[]{-1,-1,-1};
    }
}