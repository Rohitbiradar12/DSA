package Arrays;

import java.util.ArrayList;
import java.util.List;

public class Leader {

    public static void main(String[] args) {
        int arr[] = {7,10,4,3,6,5,2};
        List<Integer> res = findLeadersOpt(arr);
        System.out.println(res);
    }

    //O(n2)
    public static List<Integer> findLeaders(int[] nums){
        int n = nums.length;
        List<Integer> res = new ArrayList<>();
        for(int i=0;i<n;i++){
                boolean flag = false;
            for(int j=i+1;j<n;j++){
                if(nums[i]<=nums[j]){
                    flag = true;
                    break;
                }
            }

            if(!flag) res.add(nums[i]);
        }

        return res;
        
    }

    public static List<Integer> findLeadersOpt(int[] nums){
        int n = nums.length;
        List<Integer> res = new ArrayList<>();
         
        res.add(nums[n-1]);
        int curr = nums[n-1];

        for(int i=n-2;i>=0;i--){
            if(nums[i]>curr){
                res.add(nums[i]);
                curr = nums[i];
            }
        }

        return res;
    }
    
}
