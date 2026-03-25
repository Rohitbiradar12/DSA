package Arrays;

public class InsertAtPosition {

    public static void main(String[] args) {
        int[] arr = {1,2,3, 0, 0};
        System.out.println(insert(5, 3,arr, 5, 1));
    }

    public static int insert(int size, int countOfCurrElements, int[] arr, int x, int position){
        int index = position-1;
        for(int i=countOfCurrElements-1;i>=index;i--){
            arr[i+1] = arr[i];
        }

        arr[index] = x;
        return countOfCurrElements+1;
    }
    
}
