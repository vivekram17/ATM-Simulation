package com.exception_handling;

public class TestExcep1 {

	public static void main(String[] args) {
		dostuff();
	}
	
	 static public void  dostuff() {
		domorestuff();
	}

	public static void domorestuff() {
		try {
		System.out.println(10/0);
		}
		catch(Exception e) {
			System.out.println("Cannot divide by zero");
			e.printStackTrace();
			System.out.println(e.toString());
			System.out.println(e.getMessage());
		}
	}

}
