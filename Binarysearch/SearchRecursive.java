package Binarysearch;

public class SearchRecursive {

    public static void main(String[] args) {
        SearchRecursive searchRecursive = new SearchRecursive();
        int arr[] = {2,4,6,8,9,11,14,16};
        System.out.println(searchRecursive.searchRecursive(arr, 14, 0, 7));
    }


    public int searchRecursive(int[] arr, int target, int low, int high){
        if(low>high) return -1;

        int mid = (low + high)/2;

        if(arr[mid]==target) return mid;
        else if(arr[mid]>target) return searchRecursive(arr, target, low, mid-1);
        else return searchRecursive(arr, target, mid+1, high);
    }
    
}
