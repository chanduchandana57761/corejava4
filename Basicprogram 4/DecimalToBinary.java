import java.util.Scanner;

public class DecimalToBinary {
    public static String toBinary(long number) {
        if (number == 0) return "0";
        boolean negative = number < 0;
        StringBuilder bits = new StringBuilder();
        while (number != 0) {
            bits.append(Math.abs(number % 2));
            number /= 2;
        }
        if (negative) bits.append('-');
        return bits.reverse().toString();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println(toBinary(input.nextLong()));
    }
}
