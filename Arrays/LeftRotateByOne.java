package Arrays;

public class LeftRotateByOne {

    public static void main(String[] args) {
        int[] arr = {1,2,3,4};
        int[] ans = rotate(arr);
        for(int i=0;i<ans.length;i++){
            System.out.println(ans[i]);
        }
        }

    public static int[] rotate(int[] arr){ //[1,2,3,4] -> [2,3,4,1]
        int n = arr.length;
        int temp = arr[0];
        for(int i=1;i<n;i++){
            arr[i-1] = arr[i];
        }

        arr[n-1] = temp;

        return arr;
        
    }


    
}
