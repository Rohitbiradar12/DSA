package Math;

public class Amstrong {

    public static boolean amstrong(int n){
        int N = n;
        int sum = 0;
        while (n!=0) {
            int lastDig = n%10;
            sum += (lastDig*lastDig*lastDig);
            n /= 10;    
        }

        if(sum==N){
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
       System.out.println(amstrong(153)); 
    }
    
}
