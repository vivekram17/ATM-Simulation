package com.javapods;

import java.util.Scanner;

public class FibonacciWithRecursion {

	static int fibonacci(int num) {
		if (num <= 1) {
			return num;
		}

		return fibonacci(num - 1) + fibonacci(num - 2);
	}

	public static void main(String[] args) {
		System.out.println("Main method is started");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		for(int i=0;i<n;i++) {
			System.out.print(fibonacci(i) +" ");
		}

	}

}
