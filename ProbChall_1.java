import java.util.Scanner;
/**
* ProbChall_1 converts numbers 1-3 into Roman numerals and prints an error message for any other number.
* 1) Declare Variables
* 2) Inputs
* 3) Outputs
* 4) Close Scanner
*
* @author Lorence Sacco Salerno
* @version 3.1.0.26
* @since 02/25/2026
*/
public class ProbChall_1{
    public static void main (String[] args){
        // Step 1: Declare Variables 
        int userNumber;
        Scanner keyboard = new Scanner(System.in);

        //Step 2: Inputs
        System.out.println("Enter a number between 1 and 3:");
        userNumber = keyboard.nextInt();

        // Step 3: Output Statements
        switch(userNumber){
            case 1:
                System.out.println("1 converted to Roman Numeral is I"); 
                break;
        ////Repeat for cases 2&3
            case 2:
                System.out.println("2 converted to Roman Numeral is II"); 
                break;
            case 3:
                System.out.println("3 converted to Roman Numeral is III"); 
                break;
        ////What can you use as a catch all if the user does not enter a number from 1->3
            default:
                System.out.println(userNumber + " was not a valid number. Must be between 1 and 3."); 
                break;  
        }
        // Step 4: Close Scanner
        keyboard.close();
    }
}
