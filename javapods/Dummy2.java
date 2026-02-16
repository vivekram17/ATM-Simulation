package com.javapods;

public class Dummy2 {
	
	Dummy2(int a ,double b){
		System.out.println("int-double");
	}
	Dummy2(double a ,int b){
		System.out.println("double-int");
	}

	public static void main(String[] args) {
//		Dummy2 d = new Dummy2(5, 10); //The constructor Dummy2(int, double) is ambiguous

	}

}
