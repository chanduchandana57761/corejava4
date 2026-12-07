import java.util.Scanner;

public class StudentRankList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Invalid count.");
            sc.close();
            return;
        }

        int[] marks = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter marks of student " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
        }

        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (marks[j] > marks[i]) {
                    int temp = marks[i];
                    marks[i] = marks[j];
                    marks[j] = temp;
                }
            }
        }

        System.out.println("Rank list:");
        for (int i = 0; i < Math.min(3, n); i++) {
            System.out.println("Rank " + (i + 1) + ": " + marks[i]);
        }
        sc.close();
    }
}
