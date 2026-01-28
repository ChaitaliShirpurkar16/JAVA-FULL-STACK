package com.Inheritance;

public class Rule4 {  //it is multiple inheritance and diamond shape problem.

		public static void main(String[] args) {
			Child cd=new Child();
		}
	}
	class Parent1{
		int a=10;
		public Parent1() {
			System.out.println("this is parent1 constructor");
		}
	}
	class Parent2{
		int b=20;
		public Parent2() {
			System.out.println("this is parent2 constructor");
		}
	}
	class Child extends Parent1,Parent2{  // syntax error
		public Child() {
			System.out.println("this is child constructor");
			
		}
	}
