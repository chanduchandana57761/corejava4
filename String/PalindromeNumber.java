import java.util.Scanner;

public class PalindromeNumber {
    public static boolean isPalindrome(int number) {
        if (number < 0) return false;
        int original = number;
        long reversed = 0;
        while (number != 0) {
            reversed = reversed * 10 + number % 10;
            number /= 10;
        }
        return original == reversed;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println(isPalindrome(input.nextInt()) ? "Palindrome" : "Not Palindrome");
    }
}
