package Arrays;

public class SecondLargest {

    public static void main(String[] args) {
        int[] arr = {1};
        System.out.println(secLargestElement(arr));
    }


    public static int secLargestElement(int[] arr){
        if(arr.length==1 || arr.length==0) return -1;
        int n = arr.length;
        int max = arr[0];
        int secMax = Integer.MIN_VALUE;
        int maxIdx = 0;
        int secMaxIndex = Integer.MIN_VALUE;


        for(int i=1;i<n;i++){
            if(arr[i]>max){
                secMax = max;
                secMaxIndex = maxIdx;
                max = arr[i];  
                maxIdx = i;  
            } else if(arr[i]>secMax && arr[i]<max){
                secMax = arr[i];
                secMaxIndex = i;
            }
        }

        return secMaxIndex;
    }
    
}



