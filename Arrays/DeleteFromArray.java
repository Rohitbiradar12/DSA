package Arrays;

public class DeleteFromArray {

    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5};
        int n = delete(2, arr, 5);
        System.out.println(n);
    }


    public static int delete(int num, int[] arr, int size){
        int index = findElement(num, arr);
        for(int i=index;i<size-1;i++){
            arr[i] = arr[i+1];
        }

        return size-1;
    }

    public static int findElement(int num, int[] arr){
        for(int i=0;i<arr.length;i++){
            if(num==arr[i]){
                return i;
            }
        }

        return -1;
    }
    
}
