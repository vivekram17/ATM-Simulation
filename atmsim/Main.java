package com.atmsim;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		User u1 = new User("Chowdary", 1000, 123456789l, 1234);// name,balance,cardnum,pin

		System.out.println("Please enter your Card NUmber");
		long cardnum = sc.nextLong();
		System.out.println("Please enter your PIN ");
		int pin = sc.nextInt();

		if (cardnum == u1.getCardNum() && pin == u1.getPin()) {

			Bank b1 = new Union(u1);

			boolean status = true;

			do {
				System.out.println("Please enter the option that you wnat to proceed \n" + "1.Check Balance\n"
						+ "2.Deposit the money\n" + "3.Withdraw the money\n" + "4.Change the PIN\n" + "5.Exit");

				int option = sc.nextInt();

				switch (option) {
				case 1: {
					b1.checkBalance();
					break;
				}
				case 2: {
					System.out.println("Enter the amount you wnat to Diposit");
					double amount = sc.nextDouble();
					b1.deposit(amount);
					break;

				}
				case 3: {
					System.out.println("Enter the amount you wnat to withdraw");
					double amount = sc.nextDouble();
					b1.withdraw(amount);
					break;
				}
				case 4: {
					b1.changePin();
					break;

				}
				case 5: {
					status = false;
					System.out.println("You have exited the program !!! ");
					break;
				}
				default: {
					System.out.println("You have entered a wrong option !!!");
				}

				}
				System.out.println("Do you wnat to continue. Y/N");
				String c = sc.next();

				if (c.equalsIgnoreCase("n")) {
					status = false;
					System.out.println("You have exited the program !!! ");
					break;
				}

				System.out.println();
				System.out.println("********************************************");

			} while (status);

		} else {
			System.out.println("You have entered wrong details");
		}
		sc.close();

	}

}
