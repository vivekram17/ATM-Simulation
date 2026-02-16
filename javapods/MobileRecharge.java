package com.javapods;

import java.util.Scanner;

public class MobileRecharge {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your number");
		long number = sc.nextLong();
		plans();
		System.out.println("Enter your required plan");
		int planCode = sc.nextInt();
		PlanDescription(planCode);
	}

	public static void PlanDescription(int planCode) {
		System.out.println("\tDescription");
		switch (planCode) {
		case 1 -> System.out.println("1.Rs.199 - 1.5GB/day for 28 days");
		case 2 -> System.out.println("2.Rs.399 - 2GB/day for 56 days");
		case 3 -> System.out.println("3.Rs.599 - 3GB/day for 84 days");
		case 4 -> System.out.println("4.Rs.999 - 1.5GB/day for 28 days");
		case 5 -> System.out.println("5.You have Exited");
		default -> System.out.println("Invalid Code");
		}

	}

	static public void plans() {
		System.out.println("Plan Codes : \n" + "1 for Rs.199 \n" + "2 for Rs.399 \n" + "3 for Rs.599 \n"
				+ "4 for Rs.999 \n" + "5 for Exit");
	}

}
