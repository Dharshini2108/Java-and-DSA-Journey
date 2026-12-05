package Strings;

import java.util.*;
public class StringwithDigits {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String str = in.nextLine();
        boolean digit=true;
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)>='0' && str.charAt(i)<='9'){
                digit = true;
            }
            else{
                digit = false;
                break;
            }
        }
        if(digit && !str.isEmpty()){
            System.out.println("String contain only digits");
        }
        else{
            System.out.println("String contain not only digits");
        }
    }
}
