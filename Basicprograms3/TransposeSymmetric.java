import java.util.Scanner;

public class TransposeSymmetric {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int rows = input.nextInt();
        int cols = input.nextInt();
        int[][] matrix = new int[rows][cols];
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++) matrix[i][j] = input.nextInt();

        System.out.println("Transpose:");
        for (int j = 0; j < cols; j++) {
            for (int i = 0; i < rows; i++) {
                if (i > 0) System.out.print(" ");
                System.out.print(matrix[i][j]);
            }
            System.out.println();
        }

        boolean symmetric = rows == cols;
        if (symmetric) {
            for (int i = 0; i < rows; i++)
                for (int j = i + 1; j < cols; j++)
                    if (matrix[i][j] != matrix[j][i]) symmetric = false;
        }
        System.out.println("Symmetric: " + (symmetric ? "Yes" : "No"));
    }
}
