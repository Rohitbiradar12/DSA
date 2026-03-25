package Recrusion;

import java.util.Scanner;

public class Add {
    public static int add(int n){
        if(n==1){
            return n;
        }

      return n + add(n-1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no: ");
        int n = sc.nextInt();

        int res = add(n);
        System.out.println(res);
    }
}
