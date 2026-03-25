package Arrays;

import java.util.ArrayList;

public class Union {

    public static ArrayList<Integer> unionOfArrays(int[] arr1,int[] arr2){
        int n = arr1.length;
        int m = arr2.length;

        int i=0;
        int j=0;
        ArrayList<Integer> list = new ArrayList<>();
        while(i<n && j<m){
            if(arr1[i]<=arr2[j]){
                if(list.size()==0 || !list.contains(arr1[i])){
                    list.add(arr1[i]);
                }
                i++;
            }else if(arr2[j]<=arr1[i]){
                if(list.size()==0 || !list.contains(arr2[j])){
                    list.add(arr2[j]);
                }
                j++;
            }
        }

            while(i<n){
                if(list.size()==0 || !list.contains(arr1[i])){
                    list.add(arr1[i]);
                }
                i++;
            }

            while(j<m){
                if(list.size()==0 || !list.contains(arr2[j])){
                    list.add(arr2[j]);
                }
                j++;

            }

        return list;
        
    }

    public static void main(String[] args) {
        int[] arr1 = {1,2,2,3,4,5};
        int[] arr2 = {2,3,3,4,5,6};
        ArrayList<Integer> list = new ArrayList<>();
        list = unionOfArrays(arr1, arr2);
        System.out.println(list);
    }
    
}
