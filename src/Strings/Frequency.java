package Strings;

import java.util.*;
public class Frequency {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String str = in.nextLine();
        char[] arr = str.toCharArray();
        boolean[] visited = new boolean[arr.length];
        for(int i=0;i<arr.length;i++){
            int count=1;
            if(visited[i]){
                continue;
            }
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    count++;
                    visited[j] = true;
                }
            }
            System.out.println(arr[i]+" appears "+count+" times");
        }
    }
}
