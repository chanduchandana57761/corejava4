import java.util.Scanner;

public class MatrixMultiplication {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int rowsA = input.nextInt();
        int colsA = input.nextInt();
        int[][] a = new int[rowsA][colsA];
        for (int i = 0; i < rowsA; i++)
            for (int j = 0; j < colsA; j++) a[i][j] = input.nextInt();

        int rowsB = input.nextInt();
        int colsB = input.nextInt();
        int[][] b = new int[rowsB][colsB];
        for (int i = 0; i < rowsB; i++)
            for (int j = 0; j < colsB; j++) b[i][j] = input.nextInt();

        if (colsA != rowsB) {
            System.out.println("Matrix multiplication is not possible");
            return;
        }

        long[][] product = new long[rowsA][colsB];
        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsB; j++) {
                for (int k = 0; k < colsA; k++) product[i][j] += (long) a[i][k] * b[k][j];
            }
        }

        for (long[] row : product) {
            for (int j = 0; j < row.length; j++) {
                if (j > 0) System.out.print(" ");
                System.out.print(row[j]);
            }
            System.out.println();
        }
    }
}
