package com.Inheritance;

public class SecurityAPP {
		 public static void main(String[] args) {

		     Army army = new Army();
		     army.job();
		     army.protect();
		     army.useTank();

		     System.out.println("<<<<<ARMY>>>>>");

		     Navy navy = new Navy();
		     navy.job();
		     navy.protect();
		     navy.useShips();

		     System.out.println("<<<<<NAVY>>>>>");

		     AirForce airForce = new AirForce();
		     airForce.job();
		     airForce.protect();
		     airForce.useJets();
		     System.out.println("<<<<<AIR FORCE>>>>>x");
}
}