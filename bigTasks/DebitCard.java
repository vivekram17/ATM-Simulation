package com.bigTasks;

import java.util.Scanner;

public class DebitCard implements Payment {

	@Override
	public void makePayment(double amount) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your Card Number");
		long cardNum = sc.nextLong();

		System.out.println("The payament of " + amount + " is done from Card number : " + cardNum);
		sc.close();

	}

}
