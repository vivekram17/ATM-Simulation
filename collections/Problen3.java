package com.collections;

import java.util.ArrayList;
import java.util.List;

public class Problen3 {

	public static void main(String[] args) {

		int[] arr = { 1, 8, 5, 7, 4, 9, 8, 7 };
		int n = arr.length;
		int diff = 0;
		List<Integer> temp = new ArrayList<>();
		int[] result = new int[n];
		for (int i = 0; i < n; i++) {
			for (int j = i + 1; j < n; j++) {

				diff = j - i;

				if (arr[i] <= arr[j]) {
					diff *= arr[i];
				} else {
					diff *= arr[j];
				}

				temp.add(diff);

			}

			for (int k : temp) {
				if (k > result[i]) {
					result[i] = k;
				}
			}

			temp.clear();
		}
		for (int i : result) {
			System.out.print(i + " ");
		}
	}

}
