package com.javapods;

public class Dinner {
	
	int bill = 1875;
	int no_people = 4;
	int tip = bill *10/100;
	int total_bill = bill + tip;
	int share = total_bill/no_people;
	int remaining = total_bill%no_people;
	
	
	public static void main(String[] args) {
		Dinner d = new Dinner();
		System.out.println("Total Bill : "+d.total_bill);
		System.out.println("Tip Amount : " + d.tip);
		System.out.println("Share for People : "+d.share);
		System.out.println("Remaining Bill : " +d.remaining);
	}

}
