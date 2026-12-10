public class LeadersInArray {
    public static void main(String[] args) {
        int[] arr = {16, 17, 4, 3, 5, 2};

        System.out.print("Leaders: ");
        for (int i = 0; i < arr.length; i++) {
            int isLeader = 1;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] >= arr[i]) {
                    isLeader = 0;
                    break;
                }
            }
            if (isLeader == 1) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}
