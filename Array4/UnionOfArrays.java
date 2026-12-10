public class UnionOfArrays {
    public static void main(String[] args) {
        int[] first = {1, 2, 3, 4};
        int[] second = {3, 4, 5, 6};
        int[] union = new int[first.length + second.length];
        int size = 0;

        for (int i = 0; i < first.length; i++) {
            int exists = 0;
            for (int j = 0; j < size; j++) {
                if (union[j] == first[i]) {
                    exists = 1;
                    break;
                }
            }
            if (exists == 0) {
                union[size] = first[i];
                size++;
            }
        }

        for (int i = 0; i < second.length; i++) {
            int exists = 0;
            for (int j = 0; j < size; j++) {
                if (union[j] == second[i]) {
                    exists = 1;
                    break;
                }
            }
            if (exists == 0) {
                union[size] = second[i];
                size++;
            }
        }

        System.out.print("Union: ");
        for (int i = 0; i < size; i++) {
            System.out.print(union[i] + " ");
        }
    }
}
