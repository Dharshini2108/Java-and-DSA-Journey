package Methods;

import java.util.*;
public class Calculator {
    static void add(int a, int b){
        int sum = a+b;
        System.out.println("Sum: "+sum);
    }
    static int sub(int a, int b){
        return a-b;
    }
    static void mul(int a, int b){
        int m = a*b;
        System.out.println("Product: "+m);
    }
    static void div(int a, int b){
        if(b!=0){
            int d = a/b;
            System.out.println("Quotient: "+d);
        }
        else{
            System.out.println("Can't divide");
        }
    }
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter two numbers: ");
        int a = in.nextInt();
        int b = in.nextInt();
        add(a,b);
        System.out.println("Difference: "+sub(a,b));
        mul(a,b);
        div(a,b);
    }
}
