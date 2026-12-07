import java.util.Scanner;

public class ArrayRotation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter element: ");
            a[i] = sc.nextInt();
        }
        System.out.print("Enter left rotation count K: ");
        int k = sc.nextInt();

        if (n > 0) {
            k = ((k % n) + n) % n;
            for (int r = 0; r < k; r++) {
                int first = a[0];
                for (int i = 0; i < n - 1; i++) a[i] = a[i + 1];
                a[n - 1] = first;
            }
        }

        System.out.print("Rotated array: ");
        for (int value : a) System.out.print(value + " ");
        sc.close();
    }
}
