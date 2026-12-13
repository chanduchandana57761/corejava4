import java.util.Scanner;

public class MajorityElement {
    public static Integer findMajority(int[] values) {
        int candidate = 0;
        int votes = 0;
        for (int value : values) {
            if (votes == 0) candidate = value;
            votes += (value == candidate) ? 1 : -1;
        }

        int count = 0;
        for (int value : values) if (value == candidate) count++;
        return count > values.length / 2 ? candidate : null;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] values = new int[n];
        for (int i = 0; i < n; i++) values[i] = input.nextInt();
        Integer result = findMajority(values);
        System.out.println(result == null ? "No Majority Element" : result);
    }
}
