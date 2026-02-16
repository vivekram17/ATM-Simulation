package com.javapods;

public class GcClass {
	

	protected void finalize() {
		System.out.println("Finalyze Method");
	}
	
	public static void main(String[] args) {
		@SuppressWarnings("unused")
		GcClass g1 = new GcClass();
		GcClass g2 = new GcClass();
		GcClass g3 = new GcClass();
		g1= null;
		g2=g3;
		System.gc();
		System.out.println(g2);
		System.out.println(g3);
		System.out.println(g1);
		System.out.println("Main Method");
	}

}
