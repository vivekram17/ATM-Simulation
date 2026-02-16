package com.softwarecompany1;

public abstract class Employee {

	String name;
	double salary;

	public Employee(String name, double sal) {
		this.name = name;
		salary = sal;
	}

	abstract double calculateBonus(double salary);

}
