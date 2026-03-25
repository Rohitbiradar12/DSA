package Binarysearch;

//Search in sorted array (no duplicates)
public class SearchInSortedArray {

    public static void main(String[] args) {
        SearchInSortedArray searchInSortedArray = new SearchInSortedArray();
        int[] arr = {3,4,5,1,2};
        System.out.println(searchInSortedArray.search(arr, 3));
    }

    public int search(int[] nums, int target) {
        int n = nums.length;
        int low = 0;
        int high = n-1;

        while(low<=high){
            int mid = low + (high-low)/2;

            if(nums[mid]==target) return mid;

            if(nums[low]<=nums[mid]){
                if(nums[low]<=target && target<=nums[mid]){
                    high = mid-1;
                } else {
                    low = mid+1;
                }

            } else if(nums[mid]<=nums[high]) {
                if(nums[mid]<=target && target<=nums[high]){
                    low = mid+1;
                } else {
                    high = mid-1;
                }

            }

        }

                return -1;


    }
    
}
