package Sorting;

public class MergeSort {

    public static int[] sort(int[] arr1,int[] arr2){
        int[] res = new int[arr1.length+arr2.length];
        int i=0;
        int j=0;
        int k=0;


        while(i<arr1.length && j<arr2.length){
            if(arr1[i]<arr2[j]){
              res[k] = arr1[i];
              i++;
            }else{
                res[k] = arr2[j];
                j++;
            }
            k++;
        }


        while(i<arr1.length){
            res[k] = arr1[i];
            i++;
            k++;
        }

        while(j<arr2.length){
            res[k] = arr2[j];
            j++;
            k++;
        }
        return res;
    }


    public static void main(String[] args) {
        int[] arr1 = {2,4,6,8};
        int[] arr2 = {1,3,5,7};
        int[] mergedArray = sort(arr1, arr2);
        for(int arr:mergedArray){
            System.out.print(arr);
        }
    }
    
}
