package com.javapods;

public class Truefalsenumber {

	public static void main(String[] args) {
		
		int n = 875697824;
		int temp;
		while(n >= 1) {
			temp = n%10;
			if(temp%2 == 0) {
				System.out.println(true);
			}
			else {
				System.out.println(false);
			}
			n = n/10;
		}
	}

}
