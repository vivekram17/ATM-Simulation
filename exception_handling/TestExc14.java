package com.exception_handling;

import java.io.IOException;

public class TestExc14 {

	public static void main(String[] args) {
		try {
			System.out.println("hello");
		} catch (IOException e) {
			// TODO: handle exception
			//Unreachable catch block for IOException. This exception is never thrown from the try statement body
		}

	}

}
