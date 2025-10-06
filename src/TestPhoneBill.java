// Assignment #7: Abstract Classes & Interfaces
// Challenge #1: By Leon Harb

import java.util.Scanner;

public class TestPhoneBill {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("This program will calculate your phone bill for you");

            System.out.print("What is your call rate? ");
            double callRate = scanner.nextDouble();

            System.out.print("What is your monthly rate? ");
            double monthlyRate = scanner.nextDouble();

            System.out.print("How many minutes did you talk? ");
            int minutes = scanner.nextInt();

            LongDistanceBill bill = new LongDistanceBill(callRate, monthlyRate);
            double total = bill.calculateBill(minutes);

            System.out.println("Your monthly bill is " + total);
            
        } catch (Exception e) {
            System.out.println("Invalid input. Please enter numbers only.");
        } finally {
            scanner.close();
        }
    }
}
