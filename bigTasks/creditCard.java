package com.bigTasks;

import java.util.Scanner;

public class creditCard implements Payment {

	@Override
	public void makePayment(double amount) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your account Number");
		long accNum = sc.nextLong();

		System.out.println("The payament of " + amount + "rs. is done from account number : " + accNum);
		sc.close();

	}

}
