package Arrays;

public class MaxSubarray {

    public static void main(String[] args) {
        int[] arr = {1,3,4,-1,-3,2,4,5};
        System.out.println(maxSum(arr));
        System.out.println(maxSumOptimal(arr));
    }



    //O(n2)
    public static int maxSum(int[] arr){
        int n = arr.length;
        int maxSum = Integer.MIN_VALUE;

        for(int i=0;i<n;i++){
            int sum = 0;

            for(int j=i;j<n;j++){
                sum += arr[j];
                maxSum = Math.max(sum, maxSum);
            }   
        }

        return maxSum;

    }

    //kadane's algorithm
    public static int maxSumOptimal(int[] arr){
        int n = arr.length;
        int currSum = arr[0];
        int maxSum = arr[0];

        for(int i=1;i<n;i++){
           if(currSum>0){
            currSum += arr[i];
           } else {
            currSum = arr[i];
           }
            maxSum = Math.max(currSum, maxSum);
        }

       
        return maxSum;
    }
    
}
