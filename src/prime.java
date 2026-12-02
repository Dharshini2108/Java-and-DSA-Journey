import java.util.*;
public class prime {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        boolean isPrime = true;
        if(n<2){
            isPrime = false;
        }
        for(int i=2;i<=n/2;i++){
            if(n%i == 0) {
                isPrime = false;
                break;
            }
        }
        if(isPrime){
            System.out.println(n+" is a prime number");
        }
        else{
            System.out.println(n+" is a not prime number");
        }
    }
}
