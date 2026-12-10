public class FrequencyOfElements {
    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 3, 1, 4, 3, 2};

        for (int i = 0; i < arr.length; i++) {
            int alreadyCounted = 0;

            for (int j = 0; j < i; j++) {
                if (arr[i] == arr[j]) {
                    alreadyCounted = 1;
                    break;
                }
            }

            if (alreadyCounted == 0) {
                int count = 0;
                for (int j = 0; j < arr.length; j++) {
                    if (arr[i] == arr[j]) {
                        count++;
                    }
                }
                System.out.println(arr[i] + " appears " + count + " times");
            }
        }
    }
}
