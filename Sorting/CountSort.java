package Sorting;

public class CountSort {

    public static void sort(int arr[],int min,int max){

        int range = max - min+1;
        int[] freQ = new int[range];
        for(int i=0;i<arr.length;i++){
            int idx = arr[i]-min;
            freQ[idx]++;
        }


        for(int i=1;i<freQ.length;i++){
            freQ[i] += freQ[i-1];
        }


        int[] ans = new int[arr.length];

        for(int i=arr.length-1;i>=0;i--){
            int val = arr[i];
            int pos = freQ[val-min];
            int index = pos-1;
            ans[index] = val;
            freQ[val-min]--;
        }


        for(int i=0;i<ans.length;i++){
            arr[i] = ans[i];
        }

    }




    public static void main(String[] args) {
        int arr[] = {3,9,2,3,3,4,5,6,6,6,7,7,7,9,8,9,9};
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            min = Math.min(min,arr[i]);
            max = Math.max(max, arr[i]);
        }

        sort(arr, min, max);
        for(int num:arr){
            System.out.print(num+ " ");
        }
        
    }

    
}
