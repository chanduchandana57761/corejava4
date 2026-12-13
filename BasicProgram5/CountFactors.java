import java.util.Scanner;

public class CountFactors {
    public static int countFactors(int number) {
        int count = 0;
        for (int divisor = 1; divisor <= number / divisor; divisor++) {
            if (number % divisor == 0) {
                count += (divisor == number / divisor) ? 1 : 2;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println(countFactors(input.nextInt()));
    }
}
