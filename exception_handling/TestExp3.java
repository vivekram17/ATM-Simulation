package com.exception_handling;

public class TestExp3 {
	
	public static void main(String[] args) {
		m1();
	}

	public static void m1() {
		try {
			System.out.println("try block");
			System.exit(2); /* -->It dominates the finally block 0 means normal
							   termination and non zero means abnormal termination */
		}catch(Exception e) {
			System.out.println("catch block");
		}
		finally {
			System.out.println("finally block");
		}
	}
	
}
