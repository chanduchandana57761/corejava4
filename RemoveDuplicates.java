public class RemoveDuplicates {
    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 3, 1, 4, 3};

        System.out.print("Unique elements: ");
        for (int i = 0; i < arr.length; i++) {
            int alreadyPrinted = 0;

            for (int j = 0; j < i; j++) {
                if (arr[i] == arr[j]) {
                    alreadyPrinted = 1;
                    break;
                }
            }

            if (alreadyPrinted == 0) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}
