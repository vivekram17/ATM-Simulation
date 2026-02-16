package com.javapods;

import java.util.Scanner;

public class NewRectangle {
	
	private int RectanglePerimeter(int length, int breadth) {
		return 2 * (length + breadth);
	}

	private int RectangleArea(int length, int breadth) {
		return length * breadth;
	}
	public static void main(String[] args) {
		NewRectangle r1 = new NewRectangle();
		r1.show();
		
	}
	
	void show(){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter length in cm: ");
		int length = sc.nextInt();
		System.out.println("Enter breadth in cm: ");
		int breadth = sc.nextInt();
		int area = RectangleArea(length, breadth);
		int perimeter = RectanglePerimeter(length, breadth);
		System.out.println("Area of Rectangle : " + area + " sqcm\n"+
							"Perimeter of Rectangle : "+ perimeter + " cm");
		sc.close();
	}


}
