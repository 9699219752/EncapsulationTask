package com.task_2;

public class Main {
	
	
	public static void main(String[] args) {
		
		
		BankAccount b= new BankAccount();
		b.setholderName("Ram");
		b.setacc_num(4224242242897l);
		b.setacc_balance(2347829.454);
		
		
		System.out.println("Account Holder Name  -->" + b.getholderName());
		System.out.println("Account NUmber -->" + b.getacc_num());
	System.out.println("Account Balance -->" +b.getacc_balance());
	}

}
