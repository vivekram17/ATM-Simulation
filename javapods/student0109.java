package com.javapods;

public class student0109 {

	int id;
	String name;

	public student0109(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

	public student0109(student0109 s) {
		this.id = s.id;
		this.name = s.name;
	}

	public static void main(String[] args) {
		student0109 s1 = new student0109(1, "Ramesh");
		s1.show();
		student0109 s2 = new student0109(s1);
		s2.show();
	}

	public void show() {
		System.out.println("****************************");
		System.out.println("Student Id   : " + id);
		System.out.println("Student Name : " + name);
		System.out.println("*****************************");
	}

}
