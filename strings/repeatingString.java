package com.strings;

public class repeatingString {

	public static void main(String[] args) {
		String s = "a3b2c1";
		int count = 0;
		String result = "";
		for(int i=0;i<s.length();i=i+2) {
			count = Integer.parseInt(s.charAt(i+1)+"");
			for(int j=0;j<count;j++) {
				result += s.charAt(i);
			}
			
		}
		System.out.println(result);
	}

}
