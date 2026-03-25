package Bitwise;

public class Example2 {

    public static void main(String[] args) {
        System.out.println(binaryRepresentation(6));
        
    }

    public static String binaryRepresentation(int n){
        StringBuilder sb = new StringBuilder();
        if(n==0) return "0";
        while(n!=0){
            sb.append((n & 1)==1 ? "1" : "0");
            n = n >> 1;
        }

        return sb.reverse().toString();
    }
    
}
