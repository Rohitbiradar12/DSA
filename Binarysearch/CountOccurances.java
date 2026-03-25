package Binarysearch;

public class CountOccurances {

    public static void main(String[] args) {
        int[] arr = {1,2,3,3,3,4,4,4,4};
        CountOccurances countOccurances = new CountOccurances();
        int first = countOccurances.lowerBound(arr, 5);
        int last = countOccurances.upperBound(arr, 5)-1;
        if(first==-1) {
            System.out.println(0);
            return;
        }
        System.out.println(first + " " + last);
        System.out.println(last-first+1);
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
