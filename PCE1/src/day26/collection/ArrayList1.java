package day26.collection;

import java.util.ArrayList;

public class ArrayList1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList al = new ArrayList();
		al.add(10);
		al.add("chaitali");
		al.add(true);
		al.add(26.8);
		al.add('A');
		
		System.out.println(al);
		
		ArrayList al1 = new ArrayList();
		al1.add(10);
		al1.add("Priya");
		al1.add(30);
		al1.add(67.8);
		al1.add('A');
		System.out.println(al1);
		
		al.add(2, al1);
		
		System.out.println(al);
		System.out.println(al.contains(2));
		System.out.println(al.containsAll(al1));
		al.remove(3);
		al.set(2, 78);
		System.out.println(al);
	}

}