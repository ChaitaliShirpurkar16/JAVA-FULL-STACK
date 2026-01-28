package com.Inheritance;

public class SecurityForce {
   void job() {
     System.out.println("It is to protect the nation");
 }
   void protect() {
     System.out.println("It  provides security");
 }
}
//Child class Army
class Army extends SecurityForce {
     void protect() {
     System.out.println("Army protects borders");
 }
     void useTank() {
     System.out.println("Army uses tanks");
 }
}
//Child class Navy
class Navy extends SecurityForce {

     void protect() {
     System.out.println("Navy protects sea borders");
 }
     void useShips() {
     System.out.println("Navy uses ships");
 }
}
//Child class AirForce
class AirForce extends SecurityForce {
     void protect() {
     System.out.println("Air Force protects air space");
 }
     void useJets() {
     System.out.println("Air Force uses fighters");

 }
}
