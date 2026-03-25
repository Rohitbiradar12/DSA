package Arrays;

public class RemoveDuplicateFromSorted {

    public static void main(String[] args) {
        int arr[] = {10,10,10,20,20,30,30,30};
        System.out.println(removeDupOptimal(arr));
    }


    //brute force time:O(n) && auxspace O(n)
    public static int removeDup(int[] arr) {
        int n = arr.length;
        int[] temp = new int[n];
        temp[0] = arr[0];
        int res = 1;

        for(int i=1;i<n;i++){
            if(temp[res-1]!=arr[i]){
                temp[res] = arr[i];
                res++;
            }
        }

        for(int j=0;j<res;j++){
            arr[j] = temp[j];
        }

        return res;
    }

    //optimal TC:O(n) && SC:O(1)
    public static int removeDupOptimal(int[] arr){
        int n = arr.length;
        int res = 1;

        for(int i=1;i<n;i++){
            if(arr[res-1]!=arr[i]){
                arr[res] = arr[i];
                res++;
            }
        }

        return res;

    }

    
}
