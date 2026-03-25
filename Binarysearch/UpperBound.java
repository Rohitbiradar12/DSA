package Binarysearch;

public class UpperBound {

    public static void main(String[] args) {
        int[] arr = {1,2,2,2,3};
        UpperBound upper = new UpperBound();
        System.out.println(upper.upperBound(arr, 2));
    }


     public int upperBound(int[] nums, int x) {
        int n = nums.length;
        int res = n;
        int low = 0;
        int high = n-1;

        while(low<=high){
            int mid = low + (high-low)/2;

            if(nums[mid]>x){
                res = mid;
                high = mid-1;
            } else {
                low = mid + 1;
            }
        }

        return res;
    }
    
}
