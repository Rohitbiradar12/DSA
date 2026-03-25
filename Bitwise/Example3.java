package Bitwise;

public class Example3 {

    public static void main(String[] args) {
        System.out.println(countSet(7));
    }


    public static int countSet(int n){
        int count = 0;
        while(n!=0){
            if(n % 2 != 0){
                count++;
            }

            n >>= 1;
        }

        return count;
    }
    
}
