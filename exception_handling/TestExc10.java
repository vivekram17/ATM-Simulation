package com.exception_handling;

import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class TestExc10 {

	public static void main(String[] args) throws  FileNotFoundException{
		
		PrintWriter pw = new PrintWriter("ggg.txt");
		pw.println("hello");

	}

}
