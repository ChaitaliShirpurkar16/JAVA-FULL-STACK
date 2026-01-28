package Polymorphism;

public class TrainerClone {
	public static void main(String[] args) {
		duty(new Javatrainer1());
		duty(new AptiTrainer1());
		duty(new TestingTrainer1());
		
	}
	static void duty(Trainer2 t) {
		t.teach();
	}
}
class Trainer2 {
	void teach() {
		System.out.println("Teaches");
	}
}
class Javatrainer1 extends Trainer2{
	
	
	void teach() {  
	     System.out.println("They teaches the java programming");
	 }
	
}
class AptiTrainer1 extends Trainer2{
	void teach() {
	     System.out.println("They teaches the Aptitude training");
	 }
	
}
class TestingTrainer1 extends Trainer2{
	void teach() {
	     System.out.println("They teaches the testing trainer");
	 }
	
}  

