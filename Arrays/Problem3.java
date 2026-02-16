package com.Arrays;

public class Problem3 {

	public static void main(String[] args) {
		
		int[] arr = { 5,10,15,20 };
		
		System.out.print("{ ");
		
		for(int a : arr) {
			System.out.print(convertBin(a) + " ");
		}
		System.out.println(" }");
		
	}

	 static long convertBin(int i) {
		
		 long x = 0;
		 int flag = 1;
		 long rem = 0;
		 while(i >= 1) {
			 rem = i%2;
			 i = i/2;
			 x += rem * flag;
			 flag *= 10;
		 }
		 
		 return x;
	}

}
