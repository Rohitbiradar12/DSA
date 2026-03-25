package Arrays;

public class MaxSubArrayRotated {

    public static void main(String[] args) {
        int[] arr = {2,-1,4};
        System.out.println(max(arr));
        System.out.println(maxOptimal(arr));
    }

    public static int max(int[] nums){
        int n = nums.length;
        int maxSum  = Integer.MIN_VALUE;

        for(int i=0;i<n;i++){
            int sum = 0;
            for(int j=i;j<i+n;j++){
                sum += nums[j%n];
                maxSum = Math.max(maxSum, sum);
            }
        }

         return maxSum;
    }

    public static int maxOptimal(int[] nums){
        int maxSum = kadane(nums);
        if(maxSum<0) return maxSum;
        int n = nums.length;
        int currMin  = nums[0];
        int totalSum = sum(nums);
        int minSum = nums[0];
        int res = 0;

       for(int i=1;i<n;i++){
        if(currMin<0){
            currMin += nums[i];
        } else {
            currMin = nums[i];
        }

        minSum = Math.min(currMin, minSum);
       }

       int ans = totalSum - minSum;
       res = Math.max(ans, maxSum);

       return res;

    }

    public static int kadane(int[] arr){
        int n = arr.length;
        int curr = arr[0];
        int max = arr[0];

        for(int i=1;i<n;i++){
            if(curr>0){
                curr += arr[i];
            } else {
                curr = arr[i];
            }
             max = Math.max(curr, max);
        }

       
        return max;
    }

    public static int sum(int[] arr){
        int n = arr.length;
        int sum = 0;
        for(int i=0;i<n;i++){
            sum += arr[i];
        }

        return sum;
    }
    
}
