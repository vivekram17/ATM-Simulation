package com.javapods2;

public class InterfacesDummy1 implements i1 {

	public static void main(String[] args) {
		InterfacesDummy1 i = new InterfacesDummy1();
		
		i.show();
		i1.ship();
	}

	@Override
	public void show() {
		System.out.println("i1.show");

	}

}

interface i1 {
	void show();

	static void ship() {
		System.out.println("Hello world");
	}
}

//interface i2{
//	int show();
//}