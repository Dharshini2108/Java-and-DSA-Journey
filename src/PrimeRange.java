import java.util.*;
public class PrimeRange {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        for(int i=1;i<=n;i++){
            boolean isprime = true;
            for(int j=2;j<=i/2;j++){
                if(i%j == 0){
                    isprime = false;
                }
            }
            if(isprime){
                System.out.println(i);
            }
        }
    }
}
