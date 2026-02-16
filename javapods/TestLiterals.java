package com.javapods;

public class TestLiterals {

	public static void main(String[] args) {
//		float f1 = 0100.5; //Type mismatch: cannot convert from double to float
		float f2 = 0x123;
		float f3 = 0123.5f;
		float f4 = 100F;
		float f5 = 100.756F;
//		float f6 = 100.756; //Type mismatch: cannot convert from double to float
		float f7  = 0xabc;
		float f8 = 0x1F;
		System.out.println("*****************************************************");
		System.out.println(f2);//291.0
		System.out.println(f3);//123.5
		System.out.println(f4);//100.0
		System.out.println(f5);//100.756
		System.out.println(f7);//2748.0
		System.out.println(f8);//31.0
		System.out.println("*****************************************************");

		
		double d1 = 0100.5; 
		double d2 = 0x123;
		double d3 = 0123.5f;
		double d4 = 100F;
		double d5 = 100.756F;
		double d6 = 100.756; 
		double d7  = 0xabc;
		double d8 = 0x1f;
		double d9 = 0x1fef;
//		double d9 = 0x1f.25f; //Invalid hex literal number 
		System.out.println("*****************************************************");
		System.out.println(d1);//100.5
		System.out.println(d2);//291.0
		System.out.println(d3);//123.5
		System.out.println(d4);//100.0
		System.out.println(d5);//100.75599670410156
		System.out.println(d6);//100.756
		System.out.println(d7);//2748.0
		System.out.println(d8);//31.0
		System.out.println(d9);//8175.0
		System.out.println("*****************************************************");


	}

}
