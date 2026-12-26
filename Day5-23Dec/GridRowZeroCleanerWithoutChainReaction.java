// 21. Grid Row-Zero Cleaner (Without Chain Reaction)
// Scenario
// At GridLogic, a 3-by-3 status sheet ([[1,1,1],[1,0,1],[1,1,1]]) flags failed sectors using 0. Whenever a 0 appears, its entire row and entire column must turn to 0—careful not to turn the whole sheet into zeros accidentally while sweeping!
// First record which rows and columns hold an original 0, then apply the zeroing cleanly in a second pass.
// 1. Two-Pass Rule: Record zero rows and zero columns separately before overwriting.
// 2. Print: Display all 3 updated rows.
// Problem Requirement
// Zero out every row and column containing an original 0 inside a 3-by-3 grid without cascading.
// Sample Input


// Grid: [[1, 1, 1], [1, 0, 1], [1, 1, 1]]
// Sample Output


// [1, 0, 1]
// [0, 0, 0]
// [1, 0, 1]

import java.util.*;
public class GridRowZeroCleanerWithoutChainReaction {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[][] = new int[n][n];
        boolean rowZero[] = new boolean[n];
        boolean colZero[] = new boolean[n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                arr[i][j] = sc.nextInt();
                if(arr[i][j] == 0){
                    rowZero[i] = true;
                    colZero[j] = true;
                }
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(rowZero[i] || colZero[j]){
                    arr[i][j] = 0;
                }
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}