package com.string_handling;

public class Teststr9_StringBuilder {
	
	
	//StringBuilder is not synchronized like StringBuffer
	//so, StringBuilder is not thread safe
	//Since it does not have synchronization it is faster than StringBuffer
	
	public static void main(String[] args) {
		StringBuilder str = new StringBuilder("Motion");
		
		//append();
		str.append("Picture");//(string/char/int/boolean)
		System.out.println(str);//MotionPicture
		
		//insert()
		str.insert(6, 123);//(startIndex , string/char/int/boolean)
		System.out.println(str);//Motion123Picture
		
		//reverse()
		str.reverse();
		System.out.println(str);//erutciP321noitoM
		str.reverse();
		
		//replace(startIndex, endIndex, string/char/int/boolean)
		str.replace(6, 9, " ");
		System.out.println(str);//Motion Picture
		
		
	}
}
