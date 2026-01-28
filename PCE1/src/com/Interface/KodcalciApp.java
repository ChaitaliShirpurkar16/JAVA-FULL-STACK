package com.Interface;
import java.util.*;
public class KodcalciApp {
	    public static void main(String[] args) {
	        Scanner sc=new Scanner(System.in);
	        duty(new RupeshSoft());
	        duty(new AyushInfotech());
	    }
	    static void duty(Kodcalci k){
	        k.add();
	        k.sub();
	        k.mul();
	        k.div();
	    }
	}
	class RupeshSoft implements Kodcalci{
	    @Override
	    public void add(){ 
	        int a=10; 
	        int b=20;
	        int c=a+b;
	        System.out.println(c);
	    }
	    @Override
	    public void sub(){
	        int a=20;
	        int b=20;
	        int c=a-b;
	        System.out.println(c);
	    }
	    @Override
	    public void mul(){
	         int a=20;
	        int b=20;
	        int c=a*b;
	        System.out.println(c);
	    }
	    @Override
	    public void div(){
	        int a=20;
	        int b=20;
	        int c=a/b;
	        System.out.println(c);
	    }
	}

	class AyushInfotech implements Kodcalci{
	    public void add(){
	        Scanner sc=new Scanner(System.in);
	        int a=sc.nextInt();
	        int b=sc.nextInt();
	        int c=a+b;
	        System.out.println(c);

	    }
	    public void sub(){
	        Scanner sc=new Scanner(System.in);
	        int a=sc.nextInt();
	        int b=sc.nextInt();
	        int c=a-b;
	        System.out.println(c);
	    }
	    public void mul(){
	        Scanner sc=new Scanner(System.in);
	        int a=sc.nextInt();
	        int b=sc.nextInt();
	        int c=a*b;
	        System.out.println(c);
	    }
	    public void div(){
	        Scanner sc=new Scanner(System.in);
	        int a=sc.nextInt();
	        int b=sc.nextInt();
	        int c=a/b;
	        System.out.println(c);
	    }
	}