package com.atmsim;

import java.util.Scanner;

public class Union implements Bank {

	Scanner sc = new Scanner(System.in);
	private User user;

	public Union(User user) {
		this.user = user;
		System.out.println("Welcome user " + user.getName());
	}

	@Override
	public void changePin() {
		System.out.println("Enter your old pin");
		int oldPin = sc.nextInt();

		if (oldPin == user.getPin()) {
			System.out.println("Enter your new pin");
			int newPin = sc.nextInt();
			user.setPin(newPin);
			System.out.println("your Pin have been changed successfully");
		} else {
			System.out.println("You'r entered pin is incorrect !!!");
		}

	}

	@Override
	public void withdraw(double amount) {
		if (amount <= 0) {
			System.out.println("Please enter a valid amount");
		} else if (user.getBalance() < amount) {
			System.out.println("Insufficient Balance !!");
		} else {
			double balance = user.getBalance();
			balance -= amount;
			user.setBalance(balance);
			System.out.println("You have Withdrawn an amount of " + amount + " on Card Number " + user.getCardNum()
					+ "\n your total balance is " + user.getBalance());
		}

	}

	@Override
	public void deposit(double amount) {
		if (amount <= 0) {
			System.out.println("Please enter a valid amount");
		} else {
			double balance = user.getBalance();
			balance += amount;
			user.setBalance(balance);
			System.out.println("You have deposited an amount of " + amount + " on Card Number " + user.getCardNum()
					+ "\n your total balance is " + user.getBalance());
		}
	}

	@Override
	public void checkBalance() {
		System.out.println("Your balance is " + user.getBalance());

	}

}
