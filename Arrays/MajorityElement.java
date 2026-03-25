package Arrays;

public class MajorityElement {

    public static void main(String[] args) {
        int arr[] = {8,3,4,8,8};
        System.out.println(findMajorityElementIndex(arr));
        System.out.println(majorityElementOptimised(arr));
    }


    //O(n2)
    public static int findMajorityElementIndex(int[] nums){
        int n = nums.length;
        int maxCount = 0;

        for(int i=0;i<n;i++){
            int count = 1;
            for(int j=i+1;j<n;j++){
                if(nums[i]==nums[j]){
                    count++;
                }
            }

            maxCount = Math.max(maxCount, count);
            if(maxCount>n/2) return i;
        }

        return -1;

    }

    //Moore's Algorithm
    public static int majorityElementOptimised(int[] arr){
        int n = arr.length;
        int res = 0;
        int count = 1;

        for(int i=1;i<n;i++){
            if(arr[res]==arr[i]){
                count++;
            } else {
                count--;
            }

            if(count==0) {
                res = i;
                count = 1;
            }

        }

        return checkCandidateIsMajority(res, arr);
    }

    public static int checkCandidateIsMajority(int idx, int[] arr){
        int n = arr.length;
        int count = 0;

        for(int i=0;i<n;i++){
            if(arr[idx]==arr[i]){
                count++;
            }
        }

        return (count>n/2) ? idx : -1;
    }
    
}
