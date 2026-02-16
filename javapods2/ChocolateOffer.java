package com.javapods2;

import java.util.Scanner;

public class ChocolateOffer {
	int no_of_choco;
	int wrappers;

	public void getChoco(int choco) {

		no_of_choco = choco;
		wrappers = choco;

		while (wrappers >= 4) {
			while (choco >= 5) {
				choco -= 5;
				no_of_choco += 3;
				wrappers += 3;
			}

			while (wrappers >= 4) {
				wrappers -= 4;
				no_of_choco += 1;
				wrappers += 1;
				choco += 1;
			}
		}
		System.out.println(no_of_choco);
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("How many chocolates do you want : ");
		int choco = sc.nextInt();
		ChocolateOffer c1 = new ChocolateOffer();
		c1.getChoco(choco);
	}

}
