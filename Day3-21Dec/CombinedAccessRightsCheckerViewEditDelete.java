// 10. Combined Access Rights Checker (View, Edit, Delete)
// Scenario
// At ArchiveVault, compact numeric permission masks encode three rights inside one single number: 1 = View, 2 = Edit, and 4 = Delete. For example, permission code 5 combines View (1) and Delete (4).
// Test permission code 5 against each right independently using paired number-flag checks and print Yes/No beside each right.
// Flag Weights: View = 1, Edit = 2, Delete = 4.
// Separate Checks: Report Yes or No for View, Edit, and Delete independently.
// Problem Requirement
// Decode numeric permission flags (1=View, 2=Edit, 4=Delete) using paired number-flag checks.
// Sample Input
// Permission Code: 5
// Sample Output
// Code 5 -> View: Yes | Edit: No | Delete: Yes

import java.util.Scanner;
public class CombinedAccessRightsCheckerViewEditDelete{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int code = sc.nextInt();    
        if(code < 0 || code > 7){
            System.out.println("Invalid permission code. Please enter a number between 0 and 7.");
            return;
        }
        String view_access = (code & 1) == 1 ? "Yes" : "No";
        String edit_access = (code & 2) == 2 ? "Yes" : "No";
        String delete_access = (code & 4) == 4 ? "Yes" : "No";
        System.out.println("Code " + code + " -> View: " + view_access + " | Edit: " + edit_access + " | Delete: " + delete_access);
    }
}