import java.util.*;
public class SumofDigits {
    public static void main(String[] args){
        System.out.println("Enter a number: ");
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int temp = n;
        int sum = 0,digit;
        while(n>0){
           digit = n%10;
           sum = sum+digit;
           n = n/10;
        }
        System.out.println("Sum of digits("+temp+") = "+sum);
    }
}
