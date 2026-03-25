package Arrays;

public class MaxDiff {

    public static void main(String[] args) {
        int arr[] = {5,3,1};
        System.out.println(maxDifference(arr));
        System.out.println(maxDiffOpt(arr));
    }


    //O(n2)
    public static int maxDifference(int[] nums){
        int n = nums.length;

        if(n==1) return -1;
        int max = Integer.MIN_VALUE;

        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                max =  Math.max(max, nums[j]-nums[i]);
            }
        }

        return max;
    }


    //O(n)
    public static int maxDiffOpt(int[] nums){
        int n = nums.length;
        int min = nums[0];
        int res = Integer.MIN_VALUE;

        for(int i=1;i<n;i++){
            res = Math.max(res, nums[i]-min);
            min = Math.min(min, nums[i]);

            
        }

        return res;
    }
    
}
