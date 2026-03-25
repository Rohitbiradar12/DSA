package Bitwise;

public class Example4 {

    public static void main(String[] args) {
        System.out.println(countSetBits(4));
    }


    public static int countSetBits(int n) {
        int count = 0;
        for(int i=1;i<=n;i++){
            int x = i;
            while(x!=0){
                if(x%2!=0){
                    count++;
                }
                
                x >>= 1;
            }
        }
        
        return count;
    }
    
}
