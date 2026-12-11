public class SmallestMissing {
    public static void main(String[] args){
        
        int [] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        int smallestMissing = 1;

        for(int i = 0; i < arr.length; i++){
            if(arr[i] == smallestMissing){
                smallestMissing++;
            }
        }

        System.out.println("Smallest missing positive integer: " + smallestMissing);

    }
    
}
