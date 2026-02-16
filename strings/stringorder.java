package com.strings;

public class stringorder {

	public static void main(String[] args) {
		String s = "Love2 I1 Java3";
		
		String[] s1 = s.split(" ");
		
		String[] result = new String[s1.length];
		
		for(String word : s1) {
			int temp = Integer.parseInt(word.charAt(word.length()-1)+"") ;
			result[temp-1] = word.substring(0, word.length()-1);
		}
		for(String word : result) {
			System.out.print(word+" ");
		}
	}

}
