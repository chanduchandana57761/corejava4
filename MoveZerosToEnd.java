public class MoveZerosToEnd {
    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 3, 12};
        int nextPosition = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                arr[nextPosition] = arr[i];
                nextPosition++;
            }
        }

        while (nextPosition < arr.length) {
            arr[nextPosition] = 0;
            nextPosition++;
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
