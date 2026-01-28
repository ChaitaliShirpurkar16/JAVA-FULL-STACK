package Polymorphism;

public class TendulkarApp {

	public static void main(String[] args) { //
		Tendulkar t = new ArjunTendulkar();
		t.job();
		t.profession();
	    ((ArjunTendulkar)t).smoking();//t.smoking();
	}
}
class Tendulkar{
	void job() {
		System.out.println("Play Cricket");
	}
	void profession() {
		System.out.println("He is batsman");
	}
}
class ArjunTendulkar extends Tendulkar{
	void profession() {
		System.out.println("He is baller");
	}
	void smoking() {
		System.out.println("He is smoker");
	}
}
