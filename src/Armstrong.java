import java.util.*;
public class Armstrong {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int sum = 0, p=0,temp = n,digit;
        while(temp>0){
            p++;
            temp = temp/10;
        }
        int num = n;
        while(n>0){
            digit = n%10;
            int po = (int)Math.pow(digit,p);
            sum = sum + po;
            n = n/10;
        }
        if(num==sum){
            System.out.println(num+" is a armstrong number. ");
        }
        else{
            System.out.println(num+" is not a armstrong number. ");
        }
    }
}
