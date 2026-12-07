import java.util.Scanner;

public class ArithmeticProgression {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first term: ");
        int first = sc.nextInt();
        System.out.print("Enter common difference: ");
        int difference = sc.nextInt();
        System.out.print("Enter number of terms: ");
        int count = sc.nextInt();

        int term = first;
        int sum = 0;
        for (int i = 1; i <= count; i++) {
            System.out.print(term + " ");
            sum += term;
            term += difference;
        }
        System.out.println("\nSum: " + sum);
        sc.close();
    }
}
