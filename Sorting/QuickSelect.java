package Sorting;

public class QuickSelect {

    public static int sort(int[] arr,int low,int high,int k){
        int pivot = arr[high];
        int pi = partition(arr, low, high, pivot);
        if(pi>k){
            return sort(arr, low, pi-1, k);

        }else if(pi<k){
            return sort(arr, pi+1, high, k);

        }else{
           return pi;
        }


    }

    public static int partition(int[] arr,int low,int high,int pivot){
        int i=low;
        int j=low;
        while(i<=high){
            if(arr[i]<=pivot){
                swap(arr,i,j);
                i++;
                j++;
            }else{
                i++;
            }
        }
        return j-1;
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }


    public static void main(String[] args) {
        int[] arr = {4,2,3,6,7,1};
        int k=2;
        System.out.println(sort(arr, 0, arr.length-1, k));
    }
    
}
