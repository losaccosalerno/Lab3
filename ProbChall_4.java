import java.util.Scanner;
/**
* ProbChall_4 asks the user to input three exam scores, calculate the average, and display the letter grade.
* 1) Declare Variables
* 2) Inputs
* 3) Calculations
* 4) Letter Grades
* 5) Output Statements
* 6) Close Scanner
*
* @author Lorence Sacco Salerno
* @version 3.2.0.026
* @since 02-25-2026
*/
public class ProbChall_4 {
    public static void main (String[] args){
        // Step 1: Declare Variables
        int exam1, exam2, exam3;
        double avg;
        char grade;
        Scanner keyboard = new Scanner(System.in);
        
        // Step 2: Inputs
        System.out.print("Enter score for Exam 1: ");
        exam1 = keyboard.nextInt();
        System.out.print("Enter score for Exam 2: ");
        exam2 = keyboard.nextInt();
        System.out.print("Enter score for Exam 3: ");
        exam3 = keyboard.nextInt();
        
        // Step 3: Calculations
        avg = (double)(exam1 + exam2 + exam3) / 3;
        
        // Step 4: Letter Grades
        if (avg >= 90) {
            grade = 'A';
        } else if (avg >= 80) {
            grade = 'B';
        } else if (avg >= 70) {
            grade = 'C';
        } else if (avg >= 60) {
            grade = 'D';
        } else {
            grade = 'F';
        }
        
        ////Console Output
        // Step 5: Output Statements
        System.out.printf("Average = %.1f%n", avg);
        System.out.printf("Letter Grade = %c%n", grade);

        // Step 6: Close Scanner
        keyboard.close();
    }////end main
}////end class
