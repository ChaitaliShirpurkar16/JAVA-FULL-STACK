package Array;

public class casting {

	public static void main(String[] args) {
		byte a=10;
		int b=a ;
		System.out.println(a);  //double a=25.17; intb  b=a; // cannot convert double to int 
		System.out.println(b); //so we have to confuse the code b=(int)a;
		
		double c=25.56; //Explicit type casting
		int d;
		d = (int)c;
		System.out.println(c);
		System.out.println(d);
		
		float g=(float)10.5;
		System.out.println(g);
		
		double myDouble = 5.99d;
		int myInt =(int)myDouble;
		System.out.println(myInt);
		
		long l= 10;     //it is allow because of the long is assign as int 
		System.out.println(l);
		
		long m =214783647;
		System.out.println(m);
		
		double r = 10+10.5+10.5f; //expression 
		System.out.println(r);
	}
}