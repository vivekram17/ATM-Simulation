package com.SIS;

public class College {

	public static void main(String[] args) {
		Test t = new Test();
		t.display("rajesh");
		t.display("Ramesh", 25);
		t.display("Suresh", 25, "CSE");

	}

}

class Test {

	public void display(String name) {
		System.out.println("name : " + name);

	}

	public void display(String name, int age) {
		System.out.println("name : " + name);
		System.out.println("age : " + age);

	}

	public void display(String name, int age, String course) {
		System.out.println("name : " + name);
		System.out.println("age : " + age);
		System.out.println("course : " + course);
	}

}