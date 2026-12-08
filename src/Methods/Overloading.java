package Methods;

import java.util.*;
public class Overloading {
    static int area(int side){
        return side*side;
    }
    static int area(int l, int b){
        return l*b;
    }
    static double area(double r){
        double ar = 3.14*r*r;
        return ar;
    }
    public static void main(String[] args){
        System.out.println("Area of square (side 4): "+area(4));
        System.out.println("Area of rectangle (l:4, b:2): "+area(4,2));
        System.out.println("Area of circle (radius 2): "+area(2.0));
    }
}
