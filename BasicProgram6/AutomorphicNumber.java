import java.util.Scanner;

public class AutomorphicNumber {
    public static boolean isAutomorphic(int number) {
        if (number < 0) return false;
        long square = (long) number * number;
        long place = 10;
        int remaining = number;
        while (remaining >= 10) {
            place *= 10;
            remaining /= 10;
        }
        return square % place == number;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        System.out.println(isAutomorphic(number) ? "Automorphic" : "Not Automorphic");
    }
}
