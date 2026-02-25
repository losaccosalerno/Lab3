import java.util.Scanner;
/**
* Sorting program reads three non-negative integers and displays them in increasing order using nested if statements.
* 1) Declare Variables
* 2) Inputs
* 3) Order using nested ifs
* 4) Output Results
* 5) Close Scanner
* 
* @author Lorence Sacco Salerno
* @version 3.3.0.26
* @since 02-25-2026
*/
public class Sorting {
    public static void main (String[] args){
        // Step 1: Declare variables
        int n1, n2, n3;
        int low, med, high;
        Scanner keyboard = new Scanner(System.in);
        
        // Step 2: Inputs
        System.out.print("Enter the first number: ");
        n1 = keyboard.nextInt();
        System.out.print("Enter the second number: ");
        n2 = keyboard.nextInt();
        System.out.print("Enter the third number: ");
        n3 = keyboard.nextInt();
        
        ////Look for when n1 is smallest section
        // Step 3: Order using nested ifs
        if (n1 <= n2 && n1 <= n3) { // n1 is smallest
            low = n1;
            if (n2 <= n3) {
                med = n2;
                high = n3;
            } else {
                med = n3;
                high = n2;
            }
        ////Above n1 is smallest, now we need to figure out when n2 is smallest section
        } else if (n2 <= n1 && n2 <= n3) { // n2 is smallest
            low = n2;
            if (n1 <= n3) {
                med = n1;
                high = n3;
            } else {
                med = n3;
                high = n1;
            }
        ////Above are n1 and n2 smallest sections. Therefore, by default (else)
        } else { ////n3 is smallest
            low = n3;
            if (n1 <= n2) {
                med = n1;
                high = n2;
            } else {
                med = n2;
                high = n1;
            }
        }
        
        // Step 4: Output Results
        System.out.println("The inputs sorted smallest to largest are: " 
                           + low + " " + med + " " + high);

        // Step 5: Close Scanner
        keyboard.close();
    }////end main
}////end class
