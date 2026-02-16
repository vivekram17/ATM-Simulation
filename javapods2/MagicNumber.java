package com.javapods2;

import java.util.Scanner;

public class MagicNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int num = sc.nextInt();

		boolean flag = isMagicNum(num);

		if (flag) {
			System.out.println("This is an Magic number");
		} else {
			System.out.println("This is not an Magic number");
		}
		sc.close();
	}

	private static boolean isMagicNum(int num) {
		boolean status = false;
		while (num >= 10) {

			num = digitSum(num);

		}
		if (num == 1) {
			status = true;
		}
		return status;
	}

	static int digitSum(int num) {
		int sum = 0;
		while (num > 0) {
			sum += num % 10;
			num = num / 10;
		}
		return sum;
	}

}
