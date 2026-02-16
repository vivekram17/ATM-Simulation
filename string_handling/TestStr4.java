package com.string_handling;

public class TestStr4 {

	public static void main(String[] args) {
		String str = "Hollywood";
		System.out.println(str.length()); // 9
		
		System.out.println(str.replace('o', 'e'));//Hellyweed
		
		System.out.println(str.substring(5)); //wood
		System.out.println(str.substring(2, 6));//llyw
		
		System.out.println(str.toLowerCase());//hollywood
		System.out.println(str.toUpperCase());//HOLLYWOOD
		
		int a = 20;
		System.out.println(a+10);//30
		
		System.out.println(String.valueOf(a) + 10);//2010
	}

}
