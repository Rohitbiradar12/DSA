package Binarysearch;

public class LowerBound {

    public static void main(String[] args) {
        LowerBound lower = new LowerBound();
        int[] arr = {1,2,4,5,6,7,8,9,11};
        int ans = lower.lowerBound(arr, 9);
        System.out.println(ans);
    }


    public int lowerBound(int[] nums, int x) {
       int n = nums.length;
       int res = n;
       int low = 0;
       int high = n-1;

       while(low<=high){
        int mid = low + (high-low)/2;
        if(nums[mid]>=x){
            res = mid;
            high = mid - 1;
        } else {
            low = mid + 1;
        }
       }

       return res;
     }
    
}
