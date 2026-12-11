public class Circular {


    public static void main(String[] args) {
        int[] arr = {5, -3, 5};
        int n = arr.length;
        int max = arr[0];

        for (int i = 0; i < n; i++) {
            int sum = 0;

            for (int j = 0; j < n; j++) {
                sum = sum + arr[(i + j) % n];

                if (sum > max) {
                    max = sum;
                }
            }
        }

        System.out.println("Maximum Circular Sum: " + max);
    }
}

    

