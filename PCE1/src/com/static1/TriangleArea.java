package com.static1;
import java.util.Scanner;
public class TriangleArea {
       static double areaOfTriangle(double b, double h) {
    	   return 0.5*b*h;
       }
	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		
   System.out.print("enter the base : ");
   double b =sc.nextDouble();
   
   System.out.print("enter the height : ");
   double h =sc.nextDouble();
   
   double area = areaOfTriangle(b,h);
   System.out.println("area of triangle : " + area);
   
   sc.close();
   
	}

}
