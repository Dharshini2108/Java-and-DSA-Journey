import java.util.*;
public class LCM {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();
        int c = a*b;
        while(b!=0){
            int rem = a%b;
            a = b;
            b = rem;
        }
        int lcm = c/a;
        System.out.println("LCM is "+lcm);
    }
}
