public class SortZerosOnesTwos {
    public static void main(String[] args) {
        int[] arr = {2, 0, 1, 2, 1, 0, 2, 1};
        int countZero = 0;
        int countOne = 0;
        int countTwo = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                countZero++;
            } else if (arr[i] == 1) {
                countOne++;
            } else {
                countTwo++;
            }
        }

        int index = 0;
        for (int i = 0; i < countZero; i++) {
            arr[index++] = 0;
        }
        for (int i = 0; i < countOne; i++) {
            arr[index++] = 1;
        }
        for (int i = 0; i < countTwo; i++) {
            arr[index++] = 2;
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
