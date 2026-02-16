package com.fileio;

import java.io.File;
import java.io.IOException;

public class Testfile2 {

	public static void main(String[] args) {
		File f = new File("D:\\javaIO");
		f.mkdir();
		System.out.println(f.exists());

		File f1 = new File("D:\\javaIO", "abc.txt");

		try {
			f1.createNewFile();
			System.out.println(f1.exists());
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		String[] s1 = f.list();
		int count1 = 0;
		for(Object file:s1) {
			count1++;
			System.out.println(file);
		}
		
	}

}
