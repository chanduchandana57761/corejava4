public class FindCommonElements {
    public static void main(String[] args) {
        int[] first = {1, 2, 3, 4, 5};
        int[] second = {3, 4, 4, 6, 7};

        System.out.print("Common elements: ");
        for (int i = 0; i < first.length; i++) {
            int inSecond = 0;
            int printedBefore = 0;

            for (int j = 0; j < second.length; j++) {
                if (first[i] == second[j]) {
                    inSecond = 1;
                    break;
                }
            }
            for (int j = 0; j < i; j++) {
                if (first[i] == first[j]) {
                    printedBefore = 1;
                    break;
                }
            }

            if (inSecond == 1 && printedBefore == 0) {
                System.out.print(first[i] + " ");
            }
        }
    }
}
