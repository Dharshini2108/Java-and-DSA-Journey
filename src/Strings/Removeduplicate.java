package Strings;

import java.util.*;
public class Removeduplicate {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String str = in.nextLine();
        char[] arr = str.toCharArray();
        boolean[] visited = new boolean[arr.length];
        for(int i=0;i<arr.length;i++){
            if(visited[i]){
                continue;
            }
            System.out.print(arr[i]);
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    visited[j] = true;
                }
            }
        }
    }
}
