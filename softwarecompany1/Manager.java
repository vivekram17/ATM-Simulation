package com.softwarecompany1;

public class Manager extends Employee {

	public Manager(String name, double sal) {
		super(name, sal);

	}

	@Override
	double calculateBonus(double salary) {

		return salary + salary * 0.2;
	}

}

class Developer extends Employee {

	public Developer(String name, double sal) {
		super(name, sal);

	}

	@Override
	double calculateBonus(double salary) {

		return salary + salary * 0.1;
	}

}