package Arrays;

import java.util.*;
public class SumandAvg {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter no of elements: ");
        int n = in.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter elements: ");
        for(int i=0;i<n;i++){
            arr[i] = in.nextInt();
        }
        int sum = 0,avg;
        for(int i=0;i<n;i++){
            sum = sum+arr[i];
        }
        int av=sum/n;
        System.out.println("Sum of array is "+sum);
        System.out.println("Average of an array is "+av);
    }
}
