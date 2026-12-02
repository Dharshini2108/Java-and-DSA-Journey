import java.util.*;
public class CountofDigits {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = in.nextInt();
        int temp = n;
        int count =0,digit;
        while(temp>0){
            digit = temp % 10;
            count = count+1;
            temp = temp/10;
        }
        System.out.println("Count of digits("+n+") ="+count);
    }

}



