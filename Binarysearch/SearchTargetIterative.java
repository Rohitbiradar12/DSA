package Binarysearch;

public class SearchTargetIterative {
    public static void main(String[] args) {
        int arr[] = {2,3,5,7,9,10,14,15};
        SearchTargetIterative searchTarget = new SearchTargetIterative();
        System.out.println(searchTarget.searchIterative(arr, 34));
    }


    public int searchIterative(int[] arr, int target){
        int n = arr.length;
        int low = 0;
        int high = n-1;

        while(low<=high){
            int mid = (low+high)/2;
            if(arr[mid]==target){
                return mid;
            } else if(arr[mid]>target){
                high = mid - 1;
            } else {
                low = mid+1;
            }
        }

        return -1;
    } 
}
