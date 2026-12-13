import java.util.Scanner;

public class SecondLargest {
    public static Integer secondLargestDistinct(int[] values) {
        Integer largest = null;
        Integer second = null;
        for (int value : values) {
            if (largest == null || value > largest) {
                second = largest;
                largest = value;
            } else if (value != largest && (second == null || value > second)) {
                second = value;
            }
        }
        return second;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int count = input.nextInt();
        int[] values = new int[count];
        for (int i = 0; i < count; i++) values[i] = input.nextInt();
        Integer result = secondLargestDistinct(values);
        System.out.println(result == null ? "No second largest distinct element" : result);
    }
}
