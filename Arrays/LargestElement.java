package Arrays;

public class LargestElement {

    public static void main(String[] args) {
        int arr[] = {509, 567, 56, 37, 1000};
        System.out.println(largestOne(arr));
    }


    public static int largestOne(int[] arr){
        int n = arr.length;
        int max = arr[0];
        for(int i=1;i<n;i++){
            max = Math.max(max, arr[i]);
        }

        return max;
    }
    
}
