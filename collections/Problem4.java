package com.collections;

public class Problem4 {

	public static void main(String[] args) {
		int n=3;

		for (int i = 0; i <= n; i++) {
			for (int j = 0; j <= i; j++) {
				 if((i-j)%2 == 0) {
				System.out.print("*");
				 }
				 else {
					 System.out.print(" ");
				 }
				
			}
			System.out.println();
		}

		for (int i = n-1; i >= 0; i--) {
			for (int j = 0; j <= i; j++) {
				 if((i-j)%2 == 0) {
						System.out.print("*");
						 }
						 else {
							 System.out.print(" ");
						 }
			}
			System.out.println();

		}

	}

}
