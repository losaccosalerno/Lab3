import java.util.Scanner;
/**
* ValidDate reads a date in mm/dd/yyyy format and determines if it is a valid date, printing why it is invalid if needed.
* 1) Declare Variables
* 2) Split Using Delimiter "/"
* 3) Output Statement
* 4) Validate Month
* 5) Check for day < 1
* 6) Validate day > 31
* 7) Evauluate Day Range with SWITCH
* 8) Result Output
* 9) Close Scanner
*
* @author Lorence Sacco Salerno
* @version 3.4.0.26
* @since 02-25-2026
*/
public class ValidDate {
    public static void main (String[] args){
       // Step 1: Declare variables
        int month, day, year;
        boolean isValid = false;
        String output = "";
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter a date (mm/dd/yyyy): ");
        String input = keyboard.nextLine();

        // Step 2: Split using delimiter "/"
         String[] parts = input.split("/");
        if (parts.length != 3) {
            System.out.println("Invalid format. Please enter mm/dd/yyyy.");
            keyboard.close();
            return;
        }

        // Step 3: Output Statement
        month = Integer.parseInt(parts[0]);
        day   = Integer.parseInt(parts[1]);
        year  = Integer.parseInt(parts[2]);
        
        ////Create if-else if to look for when:
        ////Section 1, day is less than 1
        // Step 4: Validate Month
        if (month < 1 || month > 12) {
            output = month + "/" + day + "/" + year + " is not a valid date. Months must be 1 to 12.";
        }
        // Step 5: Check for day < 1
        else if (day < 1) {
            output = month + "/" + day + "/" + year + " is not a valid date. Cannot have less than 1 day in a month.";
        }
        ////Section 2, day is larger than 31
        // Step 6: Validate day > 31
        else if (day > 31) {
            output = month + "/" + day + "/" + year + " is not a valid date. Cannot have more than 31 days in any month.";
        }
        ////Section 3, btw 1 and 31 days, can use a switch that evaluates months
        // Step 7: Evauluate Day Range with SWITCH
        else {
            switch (month) {
                ////Cases for all 31 day months
                // Months with 31 days: Jan, Mar, May, Jul, Aug, Oct, Dec
                case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                    isValid = true;
                    break;

                ////Cases for all 30 day months
                // Months with 30 days: Apr, Jun, Sep, Nov
                case 4: case 6: case 9: case 11:
                    if (day <= 30) {
                        isValid = true;
                    } else {
                        output = month + "/" + day + "/" + year + " is not a valid date. Cannot have 31 days in this month.";
                    }
                    break;

                // February
                case 2:
                    // Leap year logic
                    boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
                    if (day <= 28) {
                        isValid = true;
                    } else if (day == 29 && isLeap) {
                        isValid = true;
                    } else if (day == 29 && !isLeap) {
                        output = month + "/" + day + "/" + year + " is not a valid date. Cannot have 29 days in a non-leap year.";
                    } else if (day > 29) {
                        output = month + "/" + day + "/" + year + " is not a valid date. Cannot have more than 29 days in February.";
                    }
                    break;
            }
        }
        // Step 8: Result Output
        if (isValid) {
            System.out.println(month + "/" + day + "/" + year + " is a valid date.");
        } else {
            System.out.println(output);
        }        
        // Step 9: Close Scanner
        keyboard.close();
    }
}