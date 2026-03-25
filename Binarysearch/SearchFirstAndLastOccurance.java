package Binarysearch;

public class SearchFirstAndLastOccurance {


    public static void main(String[] args) {
        int[] arr = {2,4,5,6,8,8,9};
        int res[] = new int[2];
        SearchFirstAndLastOccurance searchFirstAndLastOccurance = new SearchFirstAndLastOccurance();
        res = searchFirstAndLastOccurance.searchRange(arr, 8);
        System.out.println("first :" + res[0] + " ," + "second :" + res[1]);
    }

    public int[] searchRange(int[] nums, int target) {
        int lower = lowerBound(nums, target);
        int upper = upperBound(nums, target);
        if(lower==-1) return new int[]{-1, -1};
        return new int[]{
           lower, upper-1
        };
    }

    public int upperBound(int[] arr, int x){
        int n = arr.length;
        int idx = n;
        int low = 0;
        int high = n-1;

        while(low<=high){
            int mid = low + (high-low)/2;
            if(arr[mid]>x){
                idx = mid;
                high = mid-1;
            } else {
                low = mid+1;
            }
        }

        return idx;
    }

    public int lowerBound(int[] arr, int x){
        int n = arr.length;
        int idx = n;
        int low = 0;
        int high = n-1;

        while(low<=high){
            int mid = low + (high-low)/2;
            if(arr[mid]>=x){
                idx = mid;
                high = mid-1;
            } else {
                low = mid+1;
            }
        }

        return (idx<n && arr[idx]==x) ? idx : -1;
    }
    
}
