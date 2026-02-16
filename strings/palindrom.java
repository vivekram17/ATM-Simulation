package com.strings;

public class palindrom {

	public static void main(String[] args) {

		String[] s = { "Madam", "Hello", "Civil", "Malayalam" };

		for (String str : s) {
			String revstr = reverseString(str);
			if (revstr.equalsIgnoreCase(str)) {
				System.out.println(str + " true");
			} else {
				System.out.println(str + " false");
			}
		}
		
		
	}

	private static String reverseString(String str) {
//		String revstr = "";
//		for (int i = str.length() - 1; i >= 0; i--) {
//			revstr += str.charAt(i);
//		}
//		return revstr;
		
		
//		return new StringBuilder(str).reverse().toString();
		
		return new StringBuffer(str).reverse().toString();
	}
	
	
}
