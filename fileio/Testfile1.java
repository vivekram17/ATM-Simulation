package com.fileio;

import java.io.File;

public class Testfile1 {

	public static void main(String[] args) {
		File f = new File("D:\\abc.txt");
		System.out.println(f.exists());
	}

}
