package Sorting;

public class RadixSort {

    public static void radix(int[] arr){
        int max = Integer.MIN_VALUE;
        for(int val:arr){
            if(val>max){
                max = val;
            }
        }

       int exp = 1;
       while(exp<=max){
         countSort(arr, exp);
         exp *= 10; 
       }

    }



    public static void countSort(int[] arr,int exp){
        int range = 10;
        int freQ[] = new int[range];
        for(int i=0;i<arr.length;i++){
            freQ[arr[i]/exp%10]++;
        }

        for(int i=1;i<freQ.length;i++){
            freQ[i] += freQ[i-1];
        }

        int[] ans = new int[arr.length];
        for(int i=arr.length-1;i>=0;i--){
            int val = arr[i];
            int pos = freQ[arr[i]/exp%10];
            int idx = pos-1;
            ans[idx] = val;
            freQ[arr[i]/exp%10]--;
        }


        for(int i=0;i<ans.length;i++){
            arr[i] = ans[i];
        }
    }

    public static void main(String[] args) {
        int arr[] = {998,46,37,123,456,789,987};
        radix(arr);
        for(int a:arr){
            System.out.print(a+ " ");
        }
        
    }
    
}
