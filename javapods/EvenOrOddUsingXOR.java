package com.javapods;

import java.util.Scanner;

public class EvenOrOddUsingXOR {
	
	public static void main(String[] args) {
		System.out.println("Main method is started");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		if((n^1) == (n+1)) {
			System.out.println("This number is even ");
		}
		else {
			System.out.println("This number is odd");
			}
		sc.close();
	}
	
}
