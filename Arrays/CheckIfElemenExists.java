package Arrays;

public class CheckIfElemenExists {

    public static void main(String[] args) {
        int[] arr = {2,3,4,5,6};
        System.out.println(findElement(arr, 3));
        
    }

    public static int findElement(int[] arr, int num){
        int n = arr.length;
        for(int i=0;i<n;i++){
            if(arr[i]==num){
                return i;
            }
        }

        return -1;

    }
    
}
