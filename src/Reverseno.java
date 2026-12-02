import java.util.*;
public class Reverseno{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = in.nextInt();
        int rev=0,digit,temp=n;
        while(temp>0){
            digit = temp%10;
            rev = rev*10 + digit;
            temp = temp/10;
        }
        System.out.println("Revere of a number("+n+") = "+rev);
    }
}
