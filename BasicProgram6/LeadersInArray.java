import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class LeadersInArray {
    public static List<Integer> findLeaders(int[] values) {
        List<Integer> leaders = new ArrayList<>();
        if (values.length == 0) return leaders;
        int greatestOnRight = values[values.length - 1];
        leaders.add(greatestOnRight);
        for (int i = values.length - 2; i >= 0; i--) {
            if (values[i] >= greatestOnRight) {
                leaders.add(values[i]);
                greatestOnRight = values[i];
            }
        }
        Collections.reverse(leaders);
        return leaders;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] values = new int[n];
        for (int i = 0; i < n; i++) values[i] = input.nextInt();
        System.out.println(findLeaders(values));
    }
}
