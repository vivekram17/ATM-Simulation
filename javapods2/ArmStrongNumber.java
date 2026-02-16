package com.javapods2;

import java.util.Scanner;

public class ArmStrongNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int num = sc.nextInt();

		boolean flag = isArmStrongNum(num);

		if (flag) {
			System.out.println("This is an Armstrong number");
		} else {
			System.out.println("This is not an Armstrong number");
		}
		sc.close();
	}

	private static boolean isArmStrongNum(int num) {
		boolean status = false;
		int temp = num;
		String stnum = Integer.toString(num);
		int numCount = stnum.length();
		int r = 0;
		int sumP = 0;
		while (num > 0) {
			r = num % 10;
			num = num / 10;
			sumP = (int) (sumP + Math.pow(r,numCount ));
		}

		if (temp == sumP) {
			status = true;
		}

		return status;
	}

}
