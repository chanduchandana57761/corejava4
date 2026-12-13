import java.util.Scanner;

public class NeonNumber {
    public static boolean isNeon(int number) {
        if (number < 0) return false;
        long square = (long) number * number;
        long digitSum = 0;
        do {
            digitSum += square % 10;
            square /= 10;
        } while (square > 0);
        return digitSum == number;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        System.out.println(isNeon(number) ? "Neon Number" : "Not Neon Number");
    }
}
