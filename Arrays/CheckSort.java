package Arrays;


public class CheckSort {

    public static void main(String[] args) {
        int arr[] = {1,3,2,4,6,8};
        System.out.println(checkSorted(arr));
    }

    public static boolean checkSorted(int[] arr){
        int n = arr.length;
        for(int i=0;i<n-1;i++){
            if(arr[i]>arr[i+1]){
                return false;
            }
        }

        return true;
    }
    
}
