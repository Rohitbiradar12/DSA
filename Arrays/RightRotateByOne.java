package Arrays;

public class RightRotateByOne {

    public static void main(String[] args) {
        int[] arr = {1,2,3,4};
        int[] nums = rotate(arr);
        for(int i=0;i<nums.length;i++){
            System.out.println(nums[i]);
        }
    }


    public static int[] rotate(int[] nums){
        int n = nums.length;
        int temp = nums[n-1];

        for(int i=n-1;i>=1;i--){
            nums[i] = nums[i-1];
        }

        nums[0] = temp;

        return nums;
    }
    
}
