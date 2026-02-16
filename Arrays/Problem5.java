package com.Arrays;

public class Problem5 {

	public static void main(String[] args) {
		int[][] arr = { { 0, 1, 0, 0, 1 }, 
						{ 1, 1, 1, 0, 0 }, 
						{ 0, 0, 0, 1, 0 }, 
						{ 1, 0, 1, 0, 0 } };
		

		int n = arr.length;
		int[][] result = new int[n][2];
		
		int emptybed = 0;
		int fillbed = 0;
		int totalemptybeds = 0;
		for(int i=0;i<n;i++) {
			for(int j=0;j<arr[i].length;j++) {
				
				if(arr[i][j] == 0) {
					emptybed += 1;
				}else {
					fillbed += 1;
				}
			}
			result[i][0] = emptybed;
			result[i][1] = fillbed;
			totalemptybeds += emptybed;
			
			emptybed = 0;
			fillbed = 0;
		}
	
	int maxemptybeds = result[0][0];
	int rowofempty = 0;
	for(int k=0;k<result.length;k++) {
		if(maxemptybeds < result[k][0]) {
			maxemptybeds = result[k][0];
			rowofempty = k;
		}
	}
	
	System.out.println("Row of max Empty beds : " + rowofempty);
	System.out.println("Total no.of empty beds : "+ totalemptybeds);
	
	}

}
