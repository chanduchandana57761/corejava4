import java.util.Scanner;

public class SpiralMatrix {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int rows = input.nextInt(), cols = input.nextInt();
        int[][] matrix = new int[rows][cols];
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++) matrix[i][j] = input.nextInt();

        int top = 0, bottom = rows - 1, left = 0, right = cols - 1;
        StringBuilder result = new StringBuilder();
        while (top <= bottom && left <= right) {
            for (int j = left; j <= right; j++) append(result, matrix[top][j]);
            top++;
            for (int i = top; i <= bottom; i++) append(result, matrix[i][right]);
            right--;
            if (top <= bottom) {
                for (int j = right; j >= left; j--) append(result, matrix[bottom][j]);
                bottom--;
            }
            if (left <= right) {
                for (int i = bottom; i >= top; i--) append(result, matrix[i][left]);
                left++;
            }
        }
        System.out.println(result);
    }

    private static void append(StringBuilder result, int value) {
        if (result.length() > 0) result.append(' ');
        result.append(value);
    }
}
