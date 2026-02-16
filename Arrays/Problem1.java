package com.Arrays;

public class Problem1 {

	public static void main(String[] args) {
		int[] a = {5,3,2,1,9,4};
		int x = 0;
		
		for(int i = 0;i<a.length;i++) {
			for(int j = i+1;j<a.length;j++) {
				if(a[i] < a[j]) {
					x = a[i];
					a[i] = a[j];
					a[j] = x;
				}
			}
		}
		System.out.print("[ ");
		for(int i : a) {
			System.out.print(i + " " );
		}
		System.out.print("]");
	}

	
	

}
