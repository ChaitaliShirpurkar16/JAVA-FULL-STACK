package com.static1;

public class PlayerInheritance {
    String name;
    int age;
    String gender;
    
}

class FootBall extends PlayerInheritance {
	int goals;
	int assist;
	public FootBall(String name,int age,String gender ,int goals, int assist) {
		super();
		this.name =name;
		this.age = age;
		this.gender =gender;
		this.goals = goals;
		this.assist = assist;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) { 
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public int getGoals() {
		return goals;
	}
	public void setGoals(int goals) {
		this.goals = goals;
	}
	public int getAssist() {
		return assist;
	}
	public void setAssist(int assist) {
		this.assist = assist;
	}

}
