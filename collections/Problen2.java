package com.collections;

public class Problen2 {

	public static void main(String[] args) {
			
		int[][] arr = {{1,1,0},{1,1,1},{0,1,1}};
		
		int rows = arr.length;
		int cols = arr[0].length;
		
		boolean[] rowresult = new boolean[rows];
		boolean[] colresult = new boolean[cols];
		
		for(int i =0;i<rows;i++) {
			for(int j=0;j<cols;j++) {
				if(arr[i][j] == 0) {
					rowresult[i] = true;
					colresult[j] = true;
				}
			}
		}
		
		for(int i =0;i<rows;i++) {
			for(int j=0;j<cols;j++) {
				if(rowresult[i] || colresult[j] ) {
					arr[i][j] = 0;
				}
				
			}
		}
		
		
		for(boolean b:rowresult) {
			System.out.print(b+" ");
		}
		System.out.println();
		for(boolean b:colresult) {
			System.out.print(b+" ");
		}
		System.out.println();
		
		for(int[] i :arr) {
			for(int j:i) {
				System.out.print(j+" ");
			}
			System.out.println();
		}
		
		
	}

}
