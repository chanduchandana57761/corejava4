import java.util.Scanner;

public class FindCelebrity {
    public static int findCelebrity(int[][] knows) {
        int n = knows.length;
        if (n == 0) return -1;
        int candidate = 0;

        for (int person = 1; person < n; person++) {
            if (knows[candidate][person] == 1) candidate = person;
        }

        for (int person = 0; person < n; person++) {
            if (person != candidate &&
                (knows[candidate][person] == 1 || knows[person][candidate] == 0)) {
                return -1;
            }
        }
        return candidate;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[][] knows = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) knows[i][j] = input.nextInt();
        int celebrity = findCelebrity(knows);
        System.out.println(celebrity == -1 ? "No Celebrity" : "Celebrity = " + celebrity);
    }
}
