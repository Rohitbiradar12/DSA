package Arrays;

public class RotateByK {

    public static void rotate(int[] arr,int k){
        int n = arr.length;
        k = k%n;
        int[] temp = new int[k];
        for(int i=0;i<k;i++){
           temp[i] = arr[i];
        }


        for(int j=k;j<n;j++){
            arr[j-k] = arr[j];
        }

        int idx = 0;
        for(int d=n-k;d<n;d++){
            arr[d] = temp[idx];
            idx++;
        }
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        rotate(arr, 3);
        for(int num:arr){
            System.out.print(num+" ");
        }
    }
    
}
