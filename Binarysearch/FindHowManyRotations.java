package Binarysearch;

public class FindHowManyRotations {

    public static void main(String[] args) {
        int[] arr = {3,4,5,1,2};
        FindHowManyRotations findHowManyRotations = new FindHowManyRotations();
        System.out.println(findHowManyRotations.findRotations(arr));
    }


    public int findRotations(int[] nums){
        int n = nums.length;
        int low = 0;
        int high = n-1;
        int index = -1;
        int minimumElement = Integer.MAX_VALUE;

        while(low<=high){
            int mid = low + (high-low)/2;

            if(nums[low]<=nums[high]){
                minimumElement = nums[low];
                index = low;
                break;
            }

            if(nums[low]<=nums[mid]){
                if(nums[low]<minimumElement){
                    minimumElement = nums[low];
                    index = low;
                }
                low = mid+1;
            } else {
                    if(nums[mid]<minimumElement){
                        minimumElement = nums[mid];
                        index = mid;
                    }
                    high = mid-1;
                }
            
        }

        return index;
    }
    
}
