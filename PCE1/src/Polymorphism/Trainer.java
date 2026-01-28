package Polymorphism;

public class Trainer {
	 void teach() {
	    	System.out.println("All type of trainer's teaches .");
	    }

	}

	class Javatrainer extends Trainer{
		void teach() {
		     System.out.println("They teaches the java programming");
		 }
		
	}
	class AptiTrainer extends Trainer{
		void teach() {
		     System.out.println("They teaches the Aptitude training");
		 }
		
	}
	class TestingTrainer extends Trainer{
		void teach() {
		     System.out.println("They teaches the testing trainer");
		 }
		
	}  
	
	


