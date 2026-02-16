package com.javapods;

class Shape {
	Shape() {
		System.out.println("Shape Created");
	}

	Shape(String type) {
		System.out.println("Shape Type : " + type);
	}
}

class Rectangle extends Shape {
	Rectangle() {
		System.out.println("Rectangle Created");
	}

	Rectangle(String type, double length, double breadth) {
		super(type);
		System.out.println("Length : " + length);
		System.out.println("Breadth : " + breadth);
		System.out.println("Area : " + (length * breadth));
	}

}

public class Show {

	public static void main(String[] args) {
		Rectangle r = new Rectangle();
		System.out.println("****************************************");
		Rectangle r1 = new Rectangle("Rectangle", 5, 6);
	}
}
