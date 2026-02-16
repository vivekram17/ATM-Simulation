package com.atmsim;

public class User {

	private String name;
	private double balance;
	private long cardNum;
	private int pin;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public long getCardNum() {
		return cardNum;
	}

	public void setCardNum(long cardNum) {
		this.cardNum = cardNum;
	}

	public int getPin() {
		return pin;
	}

	public void setPin(int pin) {
		this.pin = pin;
	}

	public User(String name, double balance, long cardNum, int pin) {
		this.name = name;
		this.balance = balance;
		this.cardNum = cardNum;
		this.pin = pin;
	}

	public User() {
	}

	@Override
	public String toString() {
		return "User [name=" + name + ", balance=" + balance + ", cardNum=" + cardNum + ", pin=" + pin + "]";
	}
	
	

}
