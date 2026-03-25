package Bitwise;


//Lookup Table
public class Example6 {

    static  int[] bit = new int[256];
    public static void main(String[] args) {
        initialize();
        System.out.println(countSets(7));
    }
    
    static void initialize(){
        bit[0] = 0;
        for(int i=1;i<256;i++){
            bit[i] = bit[i & (i-1)] + 1;
        }
    }
    
    
    public static int countSets(int n){
        return bit[n & 255]
        + bit[(n >> 8) & 255]
        + bit[(n >> 16) & 255]
        + bit[(n >> 24) & 255]; 
    }
}
