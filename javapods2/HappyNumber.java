package com.javapods2;

import java.util.Scanner;

public class HappyNumber {

	public static void main(String[] args) {
		System.out.println("Main method is started");
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number : ");
		int n = sc.nextInt();

		boolean flag = happyNumber(n);

		if (flag) {
			System.out.println("It is a happy number");
		} else {
			System.out.println("It is not a happy number");
		}

	}

	private static boolean happyNumber(int num) {
		boolean isHappyNumber = false;

		while (num > 10) {
			num = digitSquareSum(num);
		}
		if (num == 1) {
			isHappyNumber = true;
		}

		return isHappyNumber;
	}

	public static int digitSquareSum(int n) {
		
		int sum = 0;
		while (n >= 1) {
			sum += (n % 10) * (n % 10);
			n = n / 10;
		}
		return sum;
	}

}
