package Arrays;

import java.util.*;
public class SecLargest {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter no of elements: ");
        int n =in.nextInt();
        System.out.println("Enter elements: ");
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = in.nextInt();
        }
        int lar=Integer.MIN_VALUE,seclar=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(arr[i]>lar){
                seclar = lar;
                lar = arr[i];
            }
            else if(seclar<arr[i] && arr[i]!=lar){
                seclar = arr[i];
            }
        }
        System.out.println("Second largest element is "+seclar);
    }
}
