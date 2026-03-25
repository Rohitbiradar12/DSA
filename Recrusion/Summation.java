package Recrusion;

import java.util.Scanner;

public class Summation {

    public static void add(int i,int sum){

        if(i<0){
            System.out.println(sum);
            return;
        }

        add(i-1,sum+i);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your no ");
        int n = sc.nextInt();

        add(n,0);
    }
    
}
