import java.util.Scanner;

public class BinaryToDecimal {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String binary = input.nextLine().trim();
        if (binary.isEmpty()) {
            System.out.println("Invalid binary number");
            return;
        }
        long decimal = 0;
        for (int i = 0; i < binary.length(); i++) {
            char digit = binary.charAt(i);
            if (digit != '0' && digit != '1') {
                System.out.println("Invalid binary number");
                return;
            }
            decimal = decimal * 2 + (digit - '0');
        }
        System.out.println(decimal);
    }
}
