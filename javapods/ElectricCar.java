package com.javapods;

class Vehicle {

	String type;

	public Vehicle(String type) {
		this.type = type;
	}
}

class Car extends Vehicle {
	String brand;

	public Car(String type, String brand) {
		super(type);
		this.brand = brand;
	}
}

public class ElectricCar extends Car {
	int batteryCap;

	public ElectricCar(String type, String brand, int batteryCap) {
		super(type, brand);
		this.batteryCap = batteryCap;
	}

	public static void main(String[] args) {
		ElectricCar e = new ElectricCar("abc", "xyz", 540);

		System.out.println("Type : " + e.type);
		System.out.println("Brand : " + e.brand);
		System.out.println("batteryCap : " + e.batteryCap);
	}
}
