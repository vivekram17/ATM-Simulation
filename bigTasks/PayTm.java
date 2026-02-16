package com.bigTasks;

import java.util.Scanner;

public class PayTm {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the amount");
		double amount = sc.nextDouble();

		if (amount > 0) {
			System.out.println("Select the payment method \n" + "1.CreditCard \n" + "2.DebitCard \n" + "3.UPI");

			int a = sc.nextInt();
			switch (a) {
			case 1: {
				Payment p = new creditCard();
				p.makePayment(amount);
				break;
			}

			case 2: {
				Payment p = new DebitCard();
				p.makePayment(amount);
				break;
			}

			case 3: {
				Payment p = new UPI();
				p.makePayment(amount);
				break;
			}

			default:
				System.out.println("Entered Wrong payment id");
			}

		} else {
			System.out.println("Invalid Amount");
		}

		sc.close();
	}

}
