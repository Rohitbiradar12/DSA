package Arrays;

public class MaxOnes {
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,1,1,1,1,1};
        System.out.println(max(arr));
    }

    public static int max(int[] nums){
        int n = nums.length;
        int idx = 0;
        int res = 0;

        while(idx<n){
            int count = 0;
            while(idx<n && nums[idx]==1){
                count++;
                idx++;
            }

            
            res = Math.max(count, res);
            idx++;
        }

        return res;
    }
    
}
