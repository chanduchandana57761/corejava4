public class MaxMinArray {


    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6};
        int n = arr.length;

        int[] temp = new int[n];

        int start = 0;
        int end = n - 1;

        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) {
                temp[i] = arr[end];
                end--;
            } else {
                temp[i] = arr[start];
                start++;
            }
        }

        System.out.println(java.util.Arrays.toString(temp));
    }
}

    

