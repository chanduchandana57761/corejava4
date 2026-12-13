import java.util.Scanner;

public class ReverseNumber {
    public static int reverse(int number) {
        long value = number;
        long reversed = 0;
        while (value != 0) {
            reversed = reversed * 10 + value % 10;
            value /= 10;
        }
        if (reversed < Integer.MIN_VALUE || reversed > Integer.MAX_VALUE) {
            throw new ArithmeticException("Reversed number is outside the int range");
        }
        return (int) reversed;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println(reverse(input.nextInt()));
    }
}
