import java.util.Scanner;

public class ATMCashWithdrawal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final double MINIMUM_BALANCE = 1000;
        System.out.print("Enter account balance: ");
        double balance = sc.nextDouble();
        System.out.print("Enter withdrawal amount: ");
        double amount = sc.nextDouble();

        if (balance < MINIMUM_BALANCE) {
            System.out.println("Account balance is below the minimum balance.");
        } else if (amount <= 0) {
            System.out.println("Enter a valid withdrawal amount.");
        } else if (amount > balance - MINIMUM_BALANCE) {
            System.out.println("Insufficient funds or minimum balance would be affected.");
        } else {
            balance -= amount;
            System.out.println("Please collect your cash.");
            System.out.println("Remaining balance: Rs." + balance);
        }
        sc.close();
    }
}
