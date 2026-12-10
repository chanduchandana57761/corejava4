public class RotateLeftByK {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int k = 2;
        int len = arr.length;
        int[] rotated = new int[len];

        k = k % len;

        for (int i = 0; i < len; i++) {
            rotated[i] = arr[(i + k) % len];
        }

        for (int i = 0; i < len; i++) {
            System.out.print(rotated[i] + " ");
        }
    }
}
