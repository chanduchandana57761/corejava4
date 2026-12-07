import java.util.Scanner;

public class CountSpecialDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = Math.abs(sc.nextInt());
        int prime = 0, even = 0, odd = 0;

        if (n == 0) even = 1;
        while (n > 0) {
            int digit = n % 10;
            if (digit == 2 || digit == 3 || digit == 5 || digit == 7) {
                prime++;
            }
            if (digit % 2 == 0) {
                even++;
            } else {
                odd++;
            }
            n /= 10;
        }

        System.out.println("Prime digits: " + prime);
        System.out.println("Even digits: " + even);
        System.out.println("Odd digits: " + odd);
        sc.close();
    }
}
