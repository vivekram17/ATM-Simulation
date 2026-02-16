package com.retailStore;

public class PremiumCustomer implements Discount {

	@Override
	public double discount(double amount) {
		
		return amount - (amount * 0.2);
	}

}
