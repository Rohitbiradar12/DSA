package Bitwise;

public class Example7{
    public static void main(String[] args) {
        System.out.println(isPowOfTwo(4));
    }






    //Most optimal
    public static boolean isPowOfTwo(int n){
        if(n==0) return false;
        return (n & (n-1)) == 0;
    }

    //Optimised
    // public static boolean isPowOfTwo(int n){
    //     if(n==0) return false;
    //     int count = 0;
    //     while(n!=0){
    //         n = (n&(n-1));
    //         count++;
    //     }

    //     return count==1;
    // }



    //Brute
    // public static boolean isPowOfTwo(int n){
    //     if(n==0) return false;

    //     while(n != 1){
    //         if(n % 2 != 0){
    //             return false;
    //         }
    //         n /= 2;
    //     }

    //     return true;
    // }
}