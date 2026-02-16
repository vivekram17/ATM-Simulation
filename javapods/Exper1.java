package com.javapods;

public class Exper1 {
	static int x = 5;

	@SuppressWarnings("static-access")
	public static void main(String[] args) {
		Exper1 e1 = new Exper1();
		e1.x = 100;
		Exper1 e2 = new Exper1();
		e2.x = 200;
		System.out.println(e1.x + " " + e2.x);
	}
}
