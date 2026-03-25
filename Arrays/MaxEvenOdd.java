package Arrays;

public class MaxEvenOdd {

    public static void main(String[] args) {
        int[] arr = {10,12,14,7,8};
        System.out.println(maxFromEvenOdd(arr));
        System.out.println(maxFromEvenOddOptimal(arr));
    }

    //O(n2)
    public static int maxFromEvenOdd(int[] nums){
        int n = nums.length;
        int maxCount = 1;

        for(int i=0;i<n;i++){
            int curr = 1;

            for(int j=i+1;j<n;j++){
                if(nums[j]%2==0 && nums[j-1]%2!=0 || nums[j]%2!=0 && nums[j-1]%2==0){
                    curr++;
                } else {
                    break;
                }
            }

            maxCount = Math.max(maxCount, curr);
        }

        return maxCount;
    }
    

    //O(n)
    public static int maxFromEvenOddOptimal(int[] arr){
        int n = arr.length;
        int curr = 1;
        int max = 1;

        for(int i=1;i<n;i++){
            if((arr[i]%2==0 && arr[i-1]%2!=0)||(arr[i]%2!=0 && arr[i-1]%2==0)){
                curr++;
            } else {
                curr = 1;
            }

            max = Math.max(max, curr);
        }

        return max;

    }
    
}
