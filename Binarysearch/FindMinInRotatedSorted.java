package Binarysearch;

public class FindMinInRotatedSorted {

    public static void main(String[] args) {
        int arr[] = {3,4,5,1,2};
        FindMinInRotatedSorted findMinInRotatedSorted = new FindMinInRotatedSorted();
        System.out.println(findMinInRotatedSorted.find(arr));
    }

    public int find(int[] arr){
        int n = arr.length;
        int low = 0;
        int high = n-1;
        int res = Integer.MAX_VALUE;

        while(low<=high){
            int mid = low + (high-low)/2;

            if(arr[low]<=arr[high]){
                res = Math.min(res, arr[low]);
                break;
            }

            if(arr[low]<=arr[mid]){
                res = Math.min(res, arr[low]);
                low = mid+1;
            } else {
                res  = Math.min(res, arr[mid]);
                high = mid-1;
            }
        }

        return res;
    }
    
}
