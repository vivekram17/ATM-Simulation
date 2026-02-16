package com.string_handling;

public class TestStr8 {

	public static void main(String[] args) {
		StringBuffer str = new StringBuffer("Motion");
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
		
		//capacity() -> Gives the capacity of the StringBuffer
		StringBuffer str1 = new StringBuffer();
		System.out.println(str1.capacity());//16
		
		StringBuffer str2 = new StringBuffer(25);
		System.out.println(str2.capacity());//25
		
		//ensureCapacity(int minimum capacity)
		str2.ensureCapacity(50);
		System.out.println(str2.capacity());//52 -->newCapacity = (oldCapacity*2) + 2
		
		
		
	}

}
