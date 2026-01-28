package com.Inheritance;

public class Rule3 {

	public static void main(String[] args) {
				Child3 cd=new Child3();

			}

		}
		class Parent3{
			public Parent3() {
				System.out.println("this is parent constructor");
			}
		}
		class Child3 extends Parent3{
			public Child3() {
				System.out.println("this is child constructor");
				
			}
		}