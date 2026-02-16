package com.Arrays;

public class Problem2 {

	public static void main(String[] args) {
		int[] arr = { 1, 2, 4, 5, 7, 9, 11,14 };

		int count = 1;

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] != count) {
				System.out.print(count + " ");
				i--;
				count++;
			} else {
				count++;
			}
		}

	}

}
