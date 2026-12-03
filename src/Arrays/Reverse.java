package Arrays;

import java.util.*;
public class Reverse {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter no of elements: ");
        int n = in.nextInt();
        int[] arr= new int[n];
        System.out.println("Enter elements: ");
        for(int i=0;i<n;i++){
            arr[i] = in.nextInt();
        }
        int start = 0,end=n-1;
        while(start<end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        System.out.println("Reversed array: ");
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
