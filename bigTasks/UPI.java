package com.bigTasks;

import java.util.Scanner;

public class UPI implements Payment {

	@Override
	public void makePayment(double amount) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your UPI Pin");
		long UpiPin = sc.nextLong();

		System.out.println("The payament of " + amount + " is done from UPI : " + UpiPin);
		sc.close();
	}
}
