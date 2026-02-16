package com.Arrays;

public class Problem4 {

	public static void main(String[] args) {

		int arr[][] = { { 1, 2 }, { 2, 10 }, { 8, 9 }, { 1, 3 } };

		int n = arr.length;
		int[] result = new int[n];

		for (int i = 0; i < n; i++) {
			int left = arr[i][0];
			int right = arr[i][1];

			for (int j = 0; j < n; j++) {
				if (i == j) {
					continue;
				}
				int left1 = arr[j][0];
				int right1 = arr[j][1];

				if (left1 >= left && right1 <= right) {
					result[i] = 1;
					break;
				}

			}
		}
		for (int i : result) {
			System.out.print(i + " ");
		}

	}

}
