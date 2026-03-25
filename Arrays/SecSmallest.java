package Arrays;

public class SecSmallest {

    public static int locate(int[] arr){
        int smallest = arr[0];
        int secSmallest = Integer.MAX_VALUE;

        for(int i=0;i<arr.length;i++){
            if(arr[i]<smallest){
                secSmallest = smallest;
                smallest = arr[i];
            }else if(arr[i]>smallest && arr[i]<secSmallest){
                secSmallest = arr[i];
            }
        }
        return secSmallest;
    }

    public static void main(String[] args) {

        int arr[] = {1,2,0,9,4,5,7,8,10};
        int ans = locate(arr);
        System.out.println(ans+" ");

        
    }
    
}
