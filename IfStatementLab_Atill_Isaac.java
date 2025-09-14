/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ifstatementlab_atill_isaac;
import java.util.Scanner;

/**
 *
 * @author Administrator
 */
public class IfStatementLab_Atill_Isaac {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // -------------------------------
        // Problem 1: Age Category Checker
        // -------------------------------
        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        if (age < 13) {
            System.out.println("You are a child.");
        } else if (age <= 19) {
            System.out.println("You are a teenager.");
        } else {
            System.out.println("You are an adult.");
        }

        // -------------------------------
        // Problem 2: Temperature Evaluator
        // -------------------------------
        System.out.print("Enter today’s temperature in Celsius: ");
        double temp = sc.nextDouble();

        if (temp < 0) {
            System.out.println("Freezing point.");
        } else if (temp <= 25) {
            System.out.println("Normal weather.");
        } else {
            System.out.println("Hot weather.");
        }

        // -------------------------------
        // Problem 3: Simple Grade Evaluator
        // -------------------------------
        System.out.print("Enter your test score (0–100): ");
        int score = sc.nextInt();

        if (score >= 90) {
            System.out.println("Excellent");
        } else if (score >= 75) {
            System.out.println("Good");
        } else {
            System.out.println("Needs Improvement");
        }

        // -------------------------------
        // Problem 4: Circle Calculator
        // -------------------------------
        System.out.print("Enter the radius of the circle: ");
        double radius = sc.nextDouble();

        if (radius <= 0) {
            System.out.println("Invalid radius.");
        } else {
            double area = Math.PI * radius * radius;
            double circumference = 2 * Math.PI * radius;

            System.out.println("Area: " + area);
            System.out.println("Circumference: " + circumference);
        }

        // -------------------------------
        // Problem 5: Even or Odd Number
        // -------------------------------
        System.out.print("Enter an integer: ");
        int number = sc.nextInt();

        if (number % 2 == 0) {
            System.out.println("The number is even.");
        } else {
            System.out.println("The number is odd.");
        }

        sc.close();
        
    }
    
}
