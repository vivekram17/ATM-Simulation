package com.javapods2;

public class PalindromeNumber {

	public static void main(String[] args) {
		System.out.println("The palindrome numbers between 100 and 200 : ");
		for (int i = 100; i <= 200; i++) {
			if (isPalindrome(i)) {
				System.out.print(i + " ");
			}
		}
	}

	private static boolean isPalindrome(int num) {
		boolean status = false;
		int temp = num;
		int reverseNum = 0;
		while (num > 0) {
			reverseNum *= 10;
			reverseNum += num % 10;
			num = num / 10;
		}
		if (reverseNum == temp) {
			status = true;
		}
		return status;
	}
}
