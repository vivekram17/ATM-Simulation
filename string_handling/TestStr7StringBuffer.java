package com.string_handling;

public class TestStr7StringBuffer {
	
	
	//StringBuffer is a mutable object 
	//we can change the string stored in the StringBuffer Variable
	//If we perform multiple changes in Strings, we end up with lot of memory leaks
	//So we use StringBuffer if we have to make lot of changes or modifications
	//Multiple threads can access it simultaneously, so it is thread safe 

	public static void main(String[] args) {
		String str = "java";
		str.concat("good");
		System.out.println(str); // java
		
		StringBuffer str1 = new StringBuffer("Java ");
		str1.append("good");
		System.out.println(str1); // java good 
		
	}

}
