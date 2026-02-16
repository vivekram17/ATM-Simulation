package com.javapods2;

public class ArmStrongNumberInRange {

	public static void main(String[] args) {
		System.out.println("The Armstrong numbers between range 100 and 450 : ");
		for (int i = 100; i <= 450; i++) {
			if (isArmStrongNum(i)) {
				System.out.print(i + " ");
			}
		}
	}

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
			sumP = (int) (sumP + Math.pow(r, numCount));
		}

		if (temp == sumP) {
			status = true;
		}
		return status;
	}

}
