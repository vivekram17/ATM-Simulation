package com.javapods;

import java.util.Scanner;

public class RestaurentBasic {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter your choice");
		System.out.println("1.Breakfast\n2.Lunch\n3.Dinner");
		int choice = sc.nextInt();
		
		System.out.println("Please enter your budget");
		double budget = sc.nextDouble();

		switch (choice) {
		case 1 -> reply55(budget);
		case 2 -> reply55(budget);
		case 3 -> reply55(budget);
		}
	}

	static void reply55(double budget) {
		if (budget < 100) {
			System.out.println("Sorry not enough money for thes meal");
		} else if (budget >= 100 && budget <= 200) {
			System.out.println("Basic meal selected");
		} else if (budget > 200) {
			System.out.println("Premium meal selected");
		} else {
			System.out.println("Please Leave");
		}
	}

}
