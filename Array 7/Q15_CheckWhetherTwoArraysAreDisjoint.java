class Q15_CheckWhetherTwoArraysAreDisjoint {
    public static void main(String[] args) {
        int[] arr1 = {1, 3, 5, 7};
        int[] arr2 = {2, 4, 6, 8};

        boolean disjoint = true;

        for (int i = 0; i < arr1.length; i++) {
            for (int j = 0; j < arr2.length; j++) {
                if (arr1[i] == arr2[j]) {
                    disjoint = false;
                    break;
                }
            }

            if (!disjoint) {
                break;
            }
        }

        System.out.println(disjoint);
    }
}
