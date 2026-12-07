import java.util.Scanner;

public class EmailValidator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter email address: ");
        String email = sc.nextLine();

        int at = email.indexOf('@');
        int dot = email.lastIndexOf('.');
        boolean valid = at > 0
                && at == email.lastIndexOf('@')
                && dot > at + 1
                && dot < email.length() - 1
                && !email.contains(" ");

        if (valid) System.out.println("Valid email address.");
        else System.out.println("Invalid email address.");
        sc.close();
    }
}
