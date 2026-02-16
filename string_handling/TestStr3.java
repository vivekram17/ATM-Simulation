package com.string_handling;

public class TestStr3 {

	public static void main(String[] args) {
		
		String str = "Photosynthesis";
		System.out.println(str.indexOf('o'));//2
		System.out.println(str.indexOf('o',3));//4
		System.out.println(str.indexOf("syn"));//5
		String substr = "the";
		System.out.println(str.indexOf(substr));//8
		System.out.println(str.indexOf(111));//2 -->It takes the int ch as in Unicode where 111 -> o
		System.out.println(str.indexOf('v'));//-1 -> If the character or substring is not present then it returns =1

	}

}
