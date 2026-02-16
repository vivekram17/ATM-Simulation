package com.javapods;

import java.util.Scanner;

public class SumOfDigits {
	
	static int sumOfDigits(int n) {
		int sum = 0;
		while(n>=1) {
			sum += n%10;
			n=n/10;
		}
		return sum;
	}

	public static void main(String[] args) {
		System.out.println("Main method is started");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		int result = sumOfDigits(n);
		System.out.println(result);
	}

}
