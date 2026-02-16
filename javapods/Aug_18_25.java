package com.javapods;

import java.util.Scanner;

public class Aug_18_25 {
	static Scanner sc = new Scanner(System.in);

	static void add(double a, double b) {
		double result = a + b;
		System.out.println("Addition for " + a + " and " + b + " is : " + result);
		System.out.println("Enter 3rd variable");
		double num3 = sc.nextDouble();
		sub(result, num3);
	}

	static void sub(double a, double b) {
		double result = a - b;
		System.out.println("Subtraction for " + a + " and " + b + " is : " + result);
		System.out.println("Enter 4th variable");
		double num4 = sc.nextDouble();
		mul(result, num4);
	}

	static void mul(double a, double b) {
		double result = a * b;
		System.out.println("Product for " + a + " and " + b + " is : " + result);
		System.out.println("Enter 5rd variable");
		double num5 = sc.nextDouble();
		div(result, num5);
	}

	static void div(double a, double b) {
		double result = a / b;
		System.out.println("Division for " + a + " and " + b + " is : " + result);
	}

	public static void main(String[] args) {
		System.out.println("Enter 1st Variable");
		double num1 = sc.nextDouble();
		System.out.println("Enter 2nd Variable");
		double num2 = sc.nextDouble();

		add(num1, num2);
	}

}
