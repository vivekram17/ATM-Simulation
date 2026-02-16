package com.exception_handling;

public class TestExc15 {

	public static void main(String[] args) {
		try {
			System.out.println("hello");
		} catch (InterruptedException e) {
			// TODO: handle exception
			//Unreachable catch block for InterruptedException. This exception is never thrown from the try statement body
			//This thing is only applicable for Checked Exceptions
		}

	}

}
