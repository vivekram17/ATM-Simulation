package com.javapods;

import java.util.Scanner;

public class ReverseNumber {

	public static void main(String[] args) {
		System.out.println("Main method is started");
		Scanner sc = new Scanner(System.in);
		long n = sc.nextLong();
		System.out.println("The reverse number is : " + reverseNumber(n));
		sc.close();

	}

	private static long reverseNumber(long n) {// 451
		int reverseNum = 0;
		while (n > 1) {
			reverseNum *= 10;
			reverseNum += (n % 10);
			n = n / 10;
		}
		return reverseNum;
	}

}
