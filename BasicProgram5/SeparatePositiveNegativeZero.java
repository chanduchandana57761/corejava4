import java.util.Scanner;

public class SeparatePositiveNegativeZero {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int positive = 0, negative = 0, zero = 0;

        for (int i = 0; i < n; i++) {
            int value = input.nextInt();
            if (value > 0) positive++;
            else if (value < 0) negative++;
            else zero++;
        }

        System.out.println("Positive = " + positive + ", Negative = " + negative + ", Zero = " + zero);
    }
}
