package com.javapods;

public class PencilCost {
	static int amount = 100;
	static int pencil_cost = 7;
	
	public void Pencils() {
		int remaining_rupees = amount % pencil_cost;
		int pencils = (amount - remaining_rupees) / pencil_cost;
		System.out.println("Number of pencils : " + pencils);
		System.out.println("Remaining Rupees : " + remaining_rupees);
		
	}

	public static void main(String[] args) {
		PencilCost p = new PencilCost();
		p.Pencils();

	}

}
