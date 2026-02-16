package com.javapods;

public class testdemo3 {
//	static void greet() {
//		System.out.println("Hello from greet");
//	}

	static int x = 5;
	static int y;
	int a = 3;
	int b;
	static {
		y = x*2;
		System.out.println("Static Block: " + y);
	}
	{
		b = a+y;
		System.out.println("Instance Block: " + b);
	}
	@SuppressWarnings("unused")
	public static void main(String[] args) {
//		testdemo3.greet();
		testdemo3 t = new testdemo3();
	}

}
