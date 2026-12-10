public class FindAllIndices {
    public static void main(String[] args) {
        int[] arr = {2, 5, 3, 5, 7, 5};
        int k = 5;
        int found = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == k) {
                System.out.println("Found at index: " + i);
                found = 1;
            }
        }

        if (found == 0) {
            System.out.println("Value not found.");
        }
    }
}
