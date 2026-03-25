package Binarysearch;

public class SearchInSortedArray2 {

    public static void main(String[] args) {
        SearchInSortedArray2 searchInSortedArray = new SearchInSortedArray2();
        int[] arr = {1,0,1,1,1};
        System.out.println(searchInSortedArray.search(arr, 0));
    }


    public boolean search(int[] nums, int target) {
        int n = nums.length;
        int low = 0;
        int high = n-1;

        while(low<=high){
            int mid = low + (high-low)/2;
            if(nums[mid]==target) return true;

            if(nums[low]==nums[mid] && nums[mid]==nums[high]){
                low++;
                high--;
                continue;
            }

            if(nums[low]<=nums[mid]){
                if(nums[low]<=target && target<=nums[mid]){
                    high = mid-1;
                } else {
                    low = mid+1;
                }
            } else {
                if(nums[mid]<=target && target<=nums[high]){
                    low = mid+1;
                } else {
                    high = mid-1;
                }
            }
        }

        return false;
    }
    
}
