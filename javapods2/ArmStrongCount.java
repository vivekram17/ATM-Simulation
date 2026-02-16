package com.javapods2;

import java.util.Scanner;

import com.javapods.demo23;

public class ArmStrongCount {

	private static boolean isArmStrongNum(int num) {
		boolean status = false;
		int temp = num;
		String stnum = Integer.toString(num);
		int numCount = stnum.length();
		int r = 0;
		int sumP = 0;
		while (num > 0) {
			r = num % 10;
			num = num / 10;
			sumP = sumP + (int) Math.pow(r, numCount);
		}

		if (temp == sumP) {
			status = true;
		}
		return status;
	}
	
	static void countArmStrong(int num) {
		boolean flag = isArmStrongNum(num);
		if (flag) {
			System.out.print(num + " ");
		} 
	
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter count value : ");
		int count = sc.nextInt();
		
	switch(count) {
	case 1 -> {
		for(int i = 0;i<10;i++) {
			countArmStrong(i);
		}
	}
	case 2 ->{
		for(int i = 10;i<100;i++) {
			countArmStrong(i);
		}
	}
	case 3 ->{
		for(int i = 100;i<1000;i++) {
			countArmStrong(i);
		}
	}
	case 4 ->{
		for(int i = 1000;i<10000;i++) {
			countArmStrong(i);
		}
	}
	case 5 ->{
		for(int i = 10000;i<100000;i++) {
			countArmStrong(i);
		}
	}
	 default ->{
		 System.out.println("Incorrect");
	 }
	}
		
	}
}



