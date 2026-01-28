package com.Inheritance;

public class Rule5 {
	public static void main(String[] args) {  //multilevel inheritance 
		Child c= new Child();
		System.out.println(c.a);
		System.out.println(c.b);
}
}
class GrandParent{
	int a= 10;
}
class Parent3 extends GrandParent {
	int b=20;
}
class Child1 extends Parent3{
	
}