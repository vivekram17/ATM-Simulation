package com.javapods;

import java.util.Scanner;

public class withArgsNoReturn {

	public static void main(String[] args) {
		

		System.out.println("Enter 1st Number : ");
		int a = sc.nextInt();
		System.out.println("Enter 2nd Number : ");
		int b = sc.nextInt();
		int sum = add(a, b);

		System.out.println("The sum of " + a + " and " + b + " is : "+ sum);

		System.out.println("Enter 3rd Number to subtract : ");
		int c = sc.nextInt();
		int diff = sub(sum, c);

		System.out.println("The diff of " + sum + " and " + c + " is : " + diff);

		System.out.println("Enter 4th Number to multiply : ");
		double d = sc.nextInt();
		double prod = mul(diff, d);
		System.out.println("The mul of " + diff + " and " + d + " is : " + prod);

		System.out.println("Enter 5th Number to divide5 : ");
		double e = sc.nextInt();
		double divi = div(prod, e);
		System.out.println("The div of " + prod + " and " + e + " is : " + divi);

	}
	static Scanner sc = new Scanner(System.in);

	public static double div(double a, double b) {
		return a / b;
	}

	public static double mul(double a, double b) {
		return a * b;
	}

	public static int sub(int a, int b) {
		return a - b;
	}

	public static int add(int a, int b) {
		return a + b;
	}

}
