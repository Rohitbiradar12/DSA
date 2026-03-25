package Binarysearch;

//floor -> largest number <= target
//ceil -> smallest number >= target
public class FloorAndCeil {

    public static void main(String[] args) {
        FloorAndCeil floorAndCeil = new FloorAndCeil();
        int[] arr = {1,3,5,7,9,11};
        floorAndCeil.findFloorCeil(arr, 6);
        
    }


    public int[] findFloorCeil(int[] arr, int k) {
        int floorIdx = upperBound(arr, k);
        int ceilIdx = lowerBound(arr, k);
        System.out.println(floorIdx + " " + ceilIdx);

        return new int[] {
            floorIdx != -1 ? arr[floorIdx] : -1,
            ceilIdx != -1 ? arr[ceilIdx] : -1
        };  
    }
    
    
    public int lowerBound(int[] arr, int k){
        int n = arr.length;
        int idx = -1;
        int low = 0;
        int high = n-1;
        
        while(low<=high){
            int mid = low + (high-low)/2;
            if(arr[mid]>=k){
                idx = mid;
                high = mid-1;
            } else {
                low = mid + 1;
            }
        }
        
        return idx;
    }
    
    public int upperBound(int[] arr, int k){
        int n = arr.length;
        int idx = -1;
        int low = 0;
        int high = n-1;
        
        while(low<=high){
            int mid = low + (high-low)/2;
            if(arr[mid]<=k){
                idx = mid;
                low = mid + 1;
            } else {
                high = mid-1;
            }
        }
        
        return idx;
    }
    
}
