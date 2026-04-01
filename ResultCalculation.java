//Create a program that takes marks of 5 subject,stores them in a 1D array,calculate total and average marks,assigns a grade and display the resul
import java.util.Scanner;

public class ResultCalculation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int marks[] = new int[5];
        int total = 0;
        double average;

        
        for (int i = 0; i < 5; i++) {
            System.out.print("Enter marks of subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();

            if (marks[i] < 0 || marks[i] > 100) {
                System.out.println("Invalid marks! Enter between 0 and 100.");
                i--; 
            }
        }

        
        System.out.println("\nSubject-wise Status:");
        for (int i = 0; i < 5; i++) {
            if (marks[i] < 40) {
                System.out.println("Subject " + (i + 1) + ": fail");
            } else {
                System.out.println("Subject " + (i + 1) + ": pass");
            }
        }

        
        for (int i = 0; i < 5; i++) {
            total += marks[i];
        }

        
        average = total / 5.0;

        
        char grade;
        if (average >= 90) {
            grade = 'A';
            System.out.println("Result : Pass");
        } else if (average >= 75) {
            grade = 'B';
        } else if (average >= 60) {
            grade = 'C';
        } else if (average >= 50) {
            grade = 'D';
        } else {
            grade = 'F';
        }

        
        System.out.println("\nTotal Marks = " + total);
        System.out.println("Average Marks = " + average);
        System.out.println("Grade = " + grade);

        
    }
}