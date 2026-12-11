class RankArray{
    public static void main(String[]args){
        int [] arr = {40, 10, 20, 30};
        int [] rank = new int[arr.length];

        for(int i = 0;i <arr.length;i++){
            int rankCount = 1;

            for(int j = 0; j < arr.length;j++){
                if(arr[i] > arr[j]){
                    rankCount++;
                }

            } 
            rank[i] = rankCount;
        }

      
        System.out.println("Array: " + java.util.Arrays.toString(arr));
        System.out.println("Ranks: " + java.util.Arrays.toString(rank));
    }
}
