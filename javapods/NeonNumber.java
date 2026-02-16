package com.javapods;

import java.util.Scanner;

public class NeonNumber {

	public static void main(String[] args) {
		System.out.println("Main method is started");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		boolean flag = isNeonNumber(n);
		if (flag) {
			System.out.println("This number is a Neon Number");
		} else {
			System.out.println("This number is not a Neon Number");
		}
	}

	static boolean isNeonNumber(int n) {
		boolean flag2 = false;
		int sum = 0;
		int square = n * n;
		while (square >= 1) {
			sum += square % 10;
			square = square / 10;
		}
		if (sum == n) {
			flag2 = true;
		}

		return flag2;
	}

}
