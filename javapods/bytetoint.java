package com.javapods;

public class bytetoint {
	
	public static void main(String[] args) {
		byte b = 1;
		switch (b) {
		case 100: System.out.println("100");
		break; 
		default:
			throw new IllegalArgumentException("Unexpected value: " + b);
		}
	}
		
}
