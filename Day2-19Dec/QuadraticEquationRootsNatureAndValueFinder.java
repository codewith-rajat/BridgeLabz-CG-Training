// 6. Quadratic Equation Roots Nature and Value Finder
// Scenario
// Engineering tutor Kabir checks quick quadratic test problems of the form ax^2 + bx + c = 0 (like a=1, b=-5, c=6). Computing the discriminant (b*b - 4*a*c) immediately tells whether two distinct real roots exist (> 0), one repeated real root exists (== 0), or no real roots exist (< 0).
// Compute and print the discriminant, root nature, and exact real roots to two decimal places when available.
// 1. Discriminant: D = b*b - 4*a*c (with a != 0).
// 2. Cases: D > 0 prints two roots; D == 0 prints one repeated root; D < 0 prints 'Complex (No Real Roots)'.
// Problem Requirement
// Classify the roots of a quadratic equation using its discriminant and display real root values when they exist.
// Sample Input


// Coefficients: a = 1, b = -5, c = 6
// Sample Output


// Discriminant: 1.00 | Nature: Two Real Roots
// Root 1: 3.00 | Root 2: 2.00

import java.util.*;
public class QuadraticEquationRootsNatureAndValueFinder{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        double d = b * b - 4 * a * c;
        if(d > 0){
            double root1 = (-b + Math.sqrt(d)) / (2 * a);
            double root2 = (-b - Math.sqrt(d)) / (2 * a);
            System.out.printf("Discriminant: %.2f ", d);
            System.out.printf("| Nature: Two Real Roots\n");
            System.out.printf("Root 1: %.2f | Root 2: %.2f\n", root1, root2);
        } else if(d == 0){
            double root = -b / (2 * a);
            System.out.printf("Discriminant: %.2f ", d);
            System.out.printf("| Nature: One Repeated Real Root\n");
            System.out.printf("Root: %.2f\n", root);
        } else {
            System.out.printf("Discriminant: %.2f ", d);
            System.out.printf("| Nature: Complex (No Real Roots)\n");
        }
    }
}