package com.Interface;

import java.util.Scanner;

public class newCalculator {

	public static void main(String[] args) {
		Scanner sc=new Scanner (System.in);
		
		System.out.println("Enter the value of a :");
		int a =sc.nextInt();
		System.out.println("Enter the value of b :");
		int b =sc.nextInt();
		
		System.out.println("Enter the Operator(+,-,*,/");
		String op = sc.next();
		sc.nextLine();
		char operator = op.charAt(0);
		
		switch(operator)
	}

}