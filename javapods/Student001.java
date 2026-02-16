package com.javapods;

public class Student001 {

	String name;
	int age;

	public Student001() {
		this.name = "Unknown";
		this.age = 18;
	}

	public static void main(String[] args) {
		Student001 s1 = new Student001();
		s1.display();
	}

	private void display() {
		System.out.println("Name : " + name);
		System.out.println("Age  : " + age);
	}

}
