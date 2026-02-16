package com.javapods;

public class convertInt {

	public static void main(String[] args) {
		int num = 88;
		int temp = 0;
		int count = 1;
		int oct = 0;
		while (num >= 1) {
			temp = num % 8;
			num = num / 8;
			oct += temp * count;
			count = count * 10;
		}
		System.out.println(oct);
	}

}
