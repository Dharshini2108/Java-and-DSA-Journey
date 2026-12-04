package Strings;

import java.util.Scanner;

public class countVowelsCon {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String str = in.nextLine();
        String s = str.toLowerCase();
        int vowel = 0,con=0;
        for(char c:s.toCharArray()){
            if(c>='a' && c<='z') {
                if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                    vowel++;
                } else {
                    con++;
                }
            }
        }
        System.out.println("No of vowels: "+vowel);
        System.out.println("No of consonant: "+con);
    }

}
