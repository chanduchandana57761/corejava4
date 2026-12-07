import java.util.Scanner;

public class NextPalindrome {
    static boolean isPalindrome(int n) {
        int temp = n;
        int reverse = 0;
        while (temp > 0) {
            reverse = reverse * 10 + temp % 10;
            temp /= 10;
        }
        return reverse == n;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int next = n + 1;
        while (next > 0 && !isPalindrome(next)) {
            next++;
        }
        System.out.println("Next palindrome: " + next);
        sc.close();
    }
}
