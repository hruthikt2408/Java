package Basic;
import java.util.Scanner;

public class ATMWithdrawal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter current account balance: ");
        double balance = scanner.nextDouble();

        System.out.print("Enter withdrawal amount: ");
        int withdrawAmount = scanner.nextInt();
        if (withdrawAmount > 0) {
            
            if (withdrawAmount % 100 == 0) {
                
                if (withdrawAmount <= balance) {
                   
                    balance = balance - withdrawAmount;
                    System.out.println("Withdrawal successful!");
                    System.out.println("Remaining balance: " + balance);
                } else {
                    System.out.println("Error: Insufficient balance.");
                }

            } else {
                System.out.println("Error: Withdrawal amount must be a multiple of 100.");
            }

        } else {
            System.out.println("Error: Withdrawal amount must be greater than zero.");
        }

        scanner.close();
    }
}