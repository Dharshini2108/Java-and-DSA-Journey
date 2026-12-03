package Arrays;

import java.util.*;
public class LinearSearch {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int[] arr = new int[]{56,83,46,90,53};
        System.out.println("Enter a element to search: ");
        int n = in.nextInt();
        boolean found = false;
        for(int i=0;i<arr.length;i++){
            if(n==arr[i]){
                found = true;
            }
        }
        if(found){
            System.out.println("Element found");
        }
        else{
            System.out.println("Element not found");
        }
    }
}
