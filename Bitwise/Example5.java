package Bitwise;


//Brain Kerningam's Algorithm
public class Example5 {

    public static void main(String[] args) {
        System.out.println(countSet(6));
    }


    public static int countSet(int n){
        int count = 0;
        while(n>0){
            n = ((n-1) & n);
            count++;
        }

        return count;
    }
    
}
