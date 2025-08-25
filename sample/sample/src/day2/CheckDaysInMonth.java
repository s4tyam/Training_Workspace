package day2;

import java.util.Scanner;

public class CheckDaysInMonth {

    public static void main(String[] args) {
       
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the month name in short form like Jan, Feb, etc.:");

            String monthInput = sc.next();
            Months input;
            try {
            input = Months.valueOf(monthInput);
            
            int numberOfDaysOfInputMonth = switch (input) {
                case Jan, Mar, May, Jul, Aug, Oct, Dec -> 31;
                case Feb -> 28;
                case Apr, Jun, Sep, Nov -> 30;
                default -> throw new InvalidMonthException("Not a valid month: " + monthInput);
            };

            System.out.println("Number of Days in the given " + input + " is " + numberOfDaysOfInputMonth);
        } catch (IllegalArgumentException | InvalidMonthException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Program executed successfully");
        }
    }
}
