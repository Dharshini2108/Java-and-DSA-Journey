package Strings;

import java.util.*;
public class ReverseStr {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String str = in.nextLine();
        int len = str.length();
        StringBuilder rev= new StringBuilder("");
        for(int i=len-1;i>=0;i--){
            rev.append(str.charAt(i));
        }
        System.out.println("Reversed string: "+rev);
    }
}
