package com.retailStore;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your bill method");
		double bill = sc.nextDouble();

		System.out.println("Are you a \n" + "1.Regular Customer \n" + "2.Premium Customer \n" + "Select 1 or 2");
		int x = sc.nextInt();

		switch (x) {
		case 1: {
			Discount r = new RegularCustomer();
			System.out.println("Your total bill is : " + r.discount(bill));
			break;
		}
		case 2: {
			Discount p = new PremiumCustomer();
			System.out.println("Your total bill is : " + p.discount(bill));
			break;
		}
		default : System.out.println("You entered an Invalid Data");
		}

		sc.close();
	}

}
