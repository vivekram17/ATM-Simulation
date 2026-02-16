package com.softwarecompany1;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter your name");
		String name = sc.nextLine();
		System.out.println("Enter your salary");
		double salary = sc.nextDouble();

		System.out.println("State your role. Manager or Developer");
		String role = sc.next();

		if (role.equalsIgnoreCase("manager")) {
			Employee m = new Manager(name, salary);
			System.out.println("The Total salary of " + m.name + " is : " + m.calculateBonus(salary));

		} else if (role.equalsIgnoreCase("developer")) {
			Employee d = new Developer(name, salary);
			System.out.println("The Total salary of " + d.name + " is : " + d.calculateBonus(salary));

		} else {
			System.out.println("You have entered Invalid data ");
		}

		sc.close();
	}

}
