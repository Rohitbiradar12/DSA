package Arrays;

import java.util.ArrayList;

public class Intersection {
    

    public static ArrayList<Integer> intersection(int[] arr1,int arr2[]){

        int n = arr1.length;
        int m = arr2.length;
        int dummy[] = new int[m];
        ArrayList<Integer> res = new ArrayList<>();
        
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){

                if(arr1[i]==arr2[j] && dummy[j]==0){
                    res.add(arr1[i]);
                    dummy[j]=1;
                    break;
                }

            }
        }
        return res;
    }

    public static void main(String[] args) {
        int[] arr1 = {1,2,3,3,4};
        int[] arr2 = {2,3,4,5,6};
        ArrayList<Integer> list = new ArrayList<>();
        list = intersection(arr1, arr2);
        System.out.println(list);
    }
}
