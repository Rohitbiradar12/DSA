package Arrays;

public class CountFrequencies {

    public static void main(String[] args) {
        int[] arr = {1,1,2};
        countFreq(arr);
    }


    public static void countFreq(int[] nums){
        int n = nums.length;
        int i=0;

        while(i<n){
            int count = 1;
            while(i+1<n && nums[i+1]==nums[i]){
                count++;
                i++;
            }             

            System.out.println(nums[i] + " : " + count);
            i++;
        }
    }
    
}
 