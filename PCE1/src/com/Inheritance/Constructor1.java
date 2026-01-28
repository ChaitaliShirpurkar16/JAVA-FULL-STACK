package com.Inheritance;

public class Constructor1 {
	public static void main(String[] args) {
		Child11 c=new Child11(100,99);
		System.out.println(c.a+" "+c.b);
	}
}
class Parent11 {
	int a;
	int b;
	public Parent11() {
		this (99,99);
		a=10;
		b=20;
		System.out.println("zero parametrize parent");
	}
	public Parent11 (int a,int b) {
		this.a=a;
		this.b=b;
		System.out.println("2 parametrize parent");
	}
}
class Child11 extends Parent11{
	public Child11() {
		a=30;
		b=40;
		System.out.println("zero parametrize child");
	}
	public Child11(int a,int b) {
		this();
		this.a=a;
		this.b=b;
		System.out.println("2 parametrize child");
	}
}
