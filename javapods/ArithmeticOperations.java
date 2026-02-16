package com.javapods;

import java.util.Scanner;

public class ArithmeticOperations {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter 1st Number : ");
		int a = sc.nextInt();
		System.out.println("Enter 2nd Number : ");
		int b = sc.nextInt();
		add(a, b);
	}

	private static void add(int a, int b) {
		int sum = a + b;
		System.out.println("Addition of " + a + " and " + b + " : " + sum);
		subtract(sum, b);

	}

	private static void subtract(int sum, int b) {
		int diff = sum - b;
		System.out.println("Subtraction of " + sum + " and " + b + " : " + diff);
		mul(diff, b);
	}

	private static void mul(int diff, int b) {
		int prod = diff * b;
		System.out.println("Multiplication of " + diff + " and " + b + " : " + prod);
		division(prod, b);

	}

	private static void division(int prod, int b) {
		int div = prod / b;
		System.out.println("division of " + prod + " and " + b + " : " + div);
		remainder(div, b);
	}

	private static void remainder(int div, int b) {
		int rem = div % b;
		System.out.println("remainder of " + div + " and " + b + " : " + rem);

	}

}
