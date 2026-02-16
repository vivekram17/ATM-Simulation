package com.javapods;

import java.util.Scanner;

public class empdetaisAug_20 {

	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
//		int id = empId();
//		String name = empFullName();
//		double sal = empSalary();
//		double bonus = empBonus();
//		System.out.println("Name of the employee is " + name + " with Employee ID "+ id +
//							" whose total salary is " + (sal + bonus));
		System.out.println(dummy());
		System.out.println(dummy2());

		sc.close();
	}

	 static int empId() {
		System.out.println("Enter employee ID.");
		return sc.nextInt();
	}

	static String empFullName() {
		System.out.println("Enter the employee name.");
		sc.nextLine();
		String fullName = sc.nextLine();
		return fullName;
	}

	static double empSalary() {
		System.out.println("Enter the Salary");
		double salary = sc.nextDouble();
		return salary;
	}

	static double empBonus() {
		System.out.println("Enter the bonus");
		return sc.nextDouble();
	}

	static int dummy() {
		return 'a';
	}

	static char dummy2() {
		return 15;
	}

}
