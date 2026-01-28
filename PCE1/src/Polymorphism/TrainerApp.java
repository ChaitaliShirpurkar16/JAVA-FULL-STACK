package Polymorphism;

public class TrainerApp {
	 public static void main(String[]args) {
		 
		 
		 
		 Trainer t;   //1st method
		 t= new Javatrainer();
		 t.teach();
		 t= new AptiTrainer();
		 t.teach();
		 t= new TestingTrainer();
		 t.teach();
		 
//		 Javatrainer jt= new Javatrainer();   //2nd method
//		 AptiTrainer at = new AptiTrainer();
//		 TestingTrainer tt = new TestingTrainer();
//		 jt.teach();
//		 at.teach();
//		 tt.teach();
	 }
	 
 }

