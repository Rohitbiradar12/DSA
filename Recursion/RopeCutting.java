package Recursion;

public class RopeCutting {

    public static void main(String[] args) {
        System.out.println(maxLen(5, 2, 5, 1));
    }

    public static int maxLen(int n, int a, int b, int c){
        if(n==0) return 0;
        if(n<0) return -1;


        int res = Math.max(maxLen(n-a, a, b, c), maxLen(n-b, a, b, c));
        int ans = Math.max(res, maxLen(n-c, a, b, c));

        if(ans==-1){
            return -1;
        }

        return ans + 1;
    }
    
}
