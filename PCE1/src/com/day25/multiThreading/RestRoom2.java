package com.day25.multiThreading;

public class RestRoom2 {
	public static void main(String[] args) throws InterruptedException {
		RestRoom r=new RestRoom();
		Thread t1=new Thread (r);
		Thread t2=new Thread(r);
		Thread t3=new Thread(r);
		t1.setName("Thor");
		t2.setName("Loki");
		t3.setName("Hulk");
		t1.start();   
		t2.start();
		t3.start();

	}

}
class RestRoom  implements Runnable{
	 synchronized public void run() {
		try {
		String tName=Thread.currentThread().getName();
		System.out.println(tName+" is enter in washroom");
		Thread.sleep(3000);
		System.out.println(tName+" is using in washroom");
		Thread.sleep(3000);
		System.out.println(tName+" is exiting in washroom");
	} catch(InterruptedException e) {
		e.printStackTrace();
	}
	}
}
