public class MergeSortedArrays {
    public static void main(String[] args) {
        int[] first = {1, 3, 5, 7};
        int[] second = {2, 4, 6, 8};
        int[] merged = new int[first.length + second.length];
        int i = 0;
        int j = 0;
        int index = 0;

        while (i < first.length && j < second.length) {
            if (first[i] <= second[j]) {
                merged[index] = first[i];
                i++;
            } else {
                merged[index] = second[j];
                j++;
            }
            index++;
        }

        while (i < first.length) {
            merged[index] = first[i];
            i++;
            index++;
        }

        while (j < second.length) {
            merged[index] = second[j];
            j++;
            index++;
        }

        for (int value : merged) {
            System.out.print(value + " ");
        }
    }
}
