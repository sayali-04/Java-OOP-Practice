/*10-12-2026: Task-2:
Write a Java program to create a class called Account with instance variables accountNumber and balance. Implement a non-parameterized constructor and parameterized constructor that initializes these variables with validation:
accountNumber should be non-null and non-empty.
balance should be non-negative.
Print an error message if the validation fails.
*/

package com.practice.constructor_2;
import java.util.Scanner;

public class Account {
	
	private String accountNumber;
	private double accountBalance;
	
	Scanner sc=new Scanner(System.in);
	
	public Account() {
		acceptDetails();
		showDetails();
	}
	public Account(String accountNumber, double accountBalance) {

	    if (accountNumber == null || accountNumber.isEmpty()) {
	        System.out.println("Invalid account number");

	    } else if (accountBalance < 0) {
	        System.out.println("Invalid balance");

	    } else {
	        setAccountNumber(accountNumber);
	        setAccountBalance(accountBalance);
	    }
	}
	public void setAccountNumber(String accountno) {
		accountNumber=accountno;
	}
	public String getAccountNumber() {
		return accountNumber;
	}
	public void setAccountBalance(double b) {
		accountBalance=b;
	}
	public double getAccountBalance() {
		return accountBalance;
	}
	
	public void acceptDetails() {
		System.out.println("Enter the Account number:");
		setAccountNumber(sc.nextLine());
		System.out.println("Enter the balance:");
		setAccountBalance(sc.nextDouble());
	}
	public void showDetails() {
		System.out.println("Account-Number:"+getAccountNumber());
		System.out.println("Account Balance:"+getAccountBalance());
	}
}
