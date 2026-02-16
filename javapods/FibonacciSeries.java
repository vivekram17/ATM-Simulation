package com.javapods;

import java.util.Scanner;

public class FibonacciSeries {

	static void fibonacci(int num) {
		int n1 = 0;
		int n2 = 1;
		int n3 = 0;
		System.out.print(n1 + " " + n2);
		for (int i = 0; i < num - 2; i++) {
			n3 = n1 + n2;
			System.out.print(" " + n3);
			n1 = n2;
			n2 = n3;
		}

	}

	public static void main(String[] args) {
		System.out.println("Main method is started");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		fibonacci(n);
	}

}
