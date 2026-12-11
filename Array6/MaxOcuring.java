public class MaxOcuring {


    public static void main(String[] args) {
        int[] arr = {4, 2, 4, 3, 2, 4, 2};

        int maxCount = 0;
        int result = arr[0];

        for (int i = 0; i < arr.length; i++) {
            int count = 0;

            for (int j = 0; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
            }

            if (count > maxCount ||
               (count == maxCount && arr[i] < result)) {
                maxCount = count;
                result = arr[i];
            }
        }

        System.out.println("Maximum Occurring Element: " + result);
    }
}

    

