package com.retailStore;

public class RegularCustomer implements Discount {

	@Override
	public double discount(double amount) {
		return amount - (amount * 0.1);
	}

}
