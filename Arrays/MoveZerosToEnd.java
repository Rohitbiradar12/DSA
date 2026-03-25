package Arrays;

public class MoveZerosToEnd {

    public static void main(String[] args) {
        int[] arr = {2,0,5,5,6,0,7,0}; 
        int[] ans = moveZeros(arr);

        for(int i=0;i<ans.length;i++){
            System.out.print(ans[i] + " ");
        }

    }


    public static int[] moveZeros(int[] arr){
        int n = arr.length;
        int index = 0;

        for(int i=0;i<n;i++){
            if(arr[i]!=0){
                if(index!=i) swap(arr, index, i);
                index++;
            }
        }

        return arr;
    }

    public static void swap(int[] arr, int i, int j){
        if(i==j) return;
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    
}
