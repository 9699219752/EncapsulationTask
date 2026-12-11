package com.task_2;

public class BankAccount {

	
	private String holderName;
	private long acc_num;
	private double acc_balance;
	
	
	public void setholderName(String name) {
		holderName=name;
		
	}
	
	public String getholderName() {
		return holderName;
		
	}
	
	
	public void setacc_num(long num) {
		acc_num =num;
		
	}
	
	public long getacc_num() {
		return acc_num;
		
	}
	
	
	public void setacc_balance(double balance) {
		acc_balance=balance;
		
	}
	
	public double getacc_balance() {
		return acc_balance;
		
	}
	
	
}
