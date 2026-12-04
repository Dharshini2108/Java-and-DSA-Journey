package Strings;

import java.util.*;
public class Strlength {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String str = in.nextLine();
        int count = 0;
        for(char c:str.toCharArray()){
            count++;
        }
        System.out.println("Length of the String: "+count);
    }
}
