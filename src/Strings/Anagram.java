package Strings;

import java.util.*;
public class Anagram {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter a string1: ");
        String s1 = in.nextLine();
        System.out.println("Enter a string2: ");
        String s2 = in.nextLine();
        s1 = s1.toLowerCase();
        s2 = s2.toLowerCase();
        if(s1.length()!=s2.length()){
            System.out.println("The strings are not anagram");
            return;
        }
        char[] str1 = s1.toCharArray();
        char[] str2 = s2.toCharArray();
        Arrays.sort(str1);
        Arrays.sort(str2);
        if(Arrays.equals(str1,str2)){
            System.out.println("The strings are anagram");
        }
        else{
            System.out.println("The strings are not anagram");
        }


    }
}
