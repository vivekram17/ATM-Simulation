package com.javapods;

public class BitWiseTask {

	static void evenOrOdd(int a) {
		int b = a % 2 & 1;
		if (b == 0)
			System.out.println("Even");
		else
			System.out.println("Odd");
	}

	public static void main(String[] args) {
		int a = 41;
		int b = 54;
//		evenOrOdd(a);
		swapNumberBitwise(a, b);
	}

	public static void swapNumberBitwise(int a, int b) {
		// & | ^
		a = (a & b) + (a | b);
		System.out.println(a);
		b = a - b;
		System.out.println(b);
		a = a - b;
		System.out.println(a);

	}

}
