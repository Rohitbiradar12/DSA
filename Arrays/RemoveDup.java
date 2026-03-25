package Arrays;

import java.util.HashSet;
import java.util.Set;

public class RemoveDup {


    //optimal  O(n) approach
    // public static int removeDUplicates(int[] arr){
    //     int i=0;
    //     for(int j=1;j<arr.length;j++){
    //         if(arr[i]!=arr[j]){
    //             arr[i+1] = arr[j];
    //             i++;
    //         }
    //     }
    //     return i+1;
    // }
  

    public static int removeDuplicates(int[] arr){
        Set<Integer> set = new HashSet<>();
        for(int i=0;i<arr.length;i++){
            set.add(arr[i]);
        }
        int idx = 0;
        for(int num:set){
            arr[idx] = num;
            idx++;
        }
        return set.size();
        
    }



    public static void main(String[] args) {
        int arr[] = {1,1,1,2,2,3,3,4,4,4,5};
        int ans = removeDuplicates(arr);
        System.out.println(ans);
    }
    
}
