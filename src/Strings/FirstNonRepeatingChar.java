package Strings;

import java.util.*;
public class FirstNonRepeatingChar {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter a string: ");
        boolean found = false;
        String str = in.nextLine();
        for(int i=0;i<str.length();i++){
            int count=0;
            for(int j=0;j<str.length();j++){
                if(str.charAt(i) == str.charAt(j)){
                    count++;
                }
            }
            if(count==1){
                found = true;
                System.out.println("First non-repeating character "+str.charAt(i));
                break;
            }
        }
        if(!found){
            System.out.println("No non-repeating character");
        }
    }
}
