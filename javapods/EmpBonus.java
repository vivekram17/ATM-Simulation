package com.javapods;

import java.util.Scanner;

public class EmpBonus {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter your Name : ");
		String name = sc.next();
		System.out.print("Enter your salary : ");
		double salary = sc.nextDouble();
		System.out.print("How many years of experience do you have : ");
		int exp = sc.nextInt();
		double bonus = 0;

		if (exp < 2) {
			bonus = salary * 5 / 100;
		} else if (exp < 5) {
			bonus = salary * 10 / 100;
		} else if (exp < 10) {
			bonus = salary * 15 / 100;
		} else if (exp >= 10) {
			bonus = salary * 20 / 100;
		} else {
			System.out.println("There is an error in the given data");
		}

		System.out.println("The bonus of " + name + " for a salary of " + salary + " is : " + bonus + "\n"
				+ "And the total salary is : " + (salary + bonus));

		sc.close();
	}

}
