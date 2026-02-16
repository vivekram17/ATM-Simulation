package com.javapods;

public class ABCcollege {

	static String collegeName = "ABC ENGINEERING COLLEGE";
	static String collegeId = "ABC15007";
	String stdName;
	int rollNumber;
	int marks;

	public ABCcollege(String stdName, int rollNumber, int marks) {
		System.out.println("A student is enrolled");
		this.stdName = stdName;
		this.rollNumber = rollNumber;
		this.marks = marks;
	}

	public void Details() {
		System.out.println("*************************************************************");
		System.out.println("Student Name : " + stdName);
		System.out.println("Roll Number : " + rollNumber);
		System.out.println("Marks : " + marks);
		System.out.println("College Name : " + collegeName);
		System.out.println("College ID : " + collegeId);
		System.out.println("*************************************************************");
	}

	public static void main(String[] args) {
		System.out.println(ABCcollege.collegeName);
		System.out.println(ABCcollege.collegeId);

		ABCcollege s1 = new ABCcollege("Ramesh", 001, 85);
		ABCcollege s2 = new ABCcollege("Rakesh", 002, 51);
		ABCcollege s3 = new ABCcollege("Rajesh", 003, 45);

		s1.Details();
		s2.Details();
		s3.Details();
	}

}
