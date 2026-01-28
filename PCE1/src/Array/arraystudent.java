package Array;
import java.util.Scanner;
public class arraystudent {
	 public static void main(String[]args) {
		  Scanner sc = new Scanner(System.in);
//		  int array[]=new int[5];               it is also a full program
//		  for (int i=0 ; i<5 ; i++) {
//			  array[i]=sc.nextInt(); 
//		  }
//		  for (int i=0;i<array.length;i++) {
//			  System.out.println(array[i]);
//		  }
		 int a[]=new int[5];
		 for(int i=0; i<5;i++) {
			 System.out.println("Please enter the marks of student"+i);
		 a[i]=sc.nextInt();
		 }
		 
//		 System.out.println("Please enter the marks of student 1");
//		 a[0]=sc.nextInt();
//		 System.out.println("Please enter the marks of student 2");
//		 a[1]=sc.nextInt();
//		 System.out.println("Please enter the marks of student 3");
//		 a[2]=sc.nextInt();
//		 System.out.println("Please enter the marks of student 4");
//		 a[3]=sc.nextInt();
//		 System.out.println("Please enter the marks of student 5");
//		 a[4]=sc.nextInt();
		 
		 
//		 o/p
		 for(int i=0;i<5;i++) {
			 System.out.println(a[i]+" ");
		 }
//		 System.out.println(a[1]+" ");
//		 System.out.println(a[2]+" ");
//		 System.out.println(a[3]+" ");
//		 System.out.println(a[4]+" ");
		 }
}
