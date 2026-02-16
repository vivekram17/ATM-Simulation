package com.atmsim;

public interface Bank {

	void changePin();

	void withdraw(double amount);

	void deposit(double amount);

	void checkBalance();

}
