package com.braindata.bankmanagement.serviceImpl;

import java.util.Scanner;
import com.braindata.bankmanagement.model.Account;
import com.braindata.bankmanagement.service.*;

public class Sbi implements Rbi {

	Account account = new Account();
	Scanner sc = new Scanner(System.in);

	public void createAccount() {

		while (true) {

			System.out.println("Enter your Account Number");
			int accNo = sc.nextInt();

			int count = 0;
			int temp = accNo;

			while (temp != 0) {
				count++;
				temp = temp / 10;
			}

			if (count == 8) {
				account.setAccNo(accNo);
				System.out.println("Account number is successfully saved");
				break;
			} else {
				System.out.println("Accont number must have 8 digit");
			}
		}

		while (true) {
			System.out.println("Enter your Name");
			String name = sc.next();

			int count = 0;

			for (int i = 0; i < name.length(); i++) {
				char ch = name.charAt(i);

				if (!((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z') || ch == ' ')) {

					count++;
				}

			}

			if (count == 0) {
				account.setName(name);
				System.out.println("Name is successfully saved");
				break;

			} else {
				System.out.println("Enter valid Name");
			}

		}

		while (true) {
			System.out.println("Enter 10 digit Mobile number");
			String mobNo = sc.next();

			long mobN = Long.parseLong(mobNo);

			int count = 0;

			while (mobN != 0) {
				count++;

				mobN = mobN / 10;
			}
			if (count == 10) {
				account.setMobNo(mobNo);
				System.out.println("Mobile number is successfully saved");
				break;

			} else {
				System.out.println("Enter valid 10 digit Mobile number");
			}
		}

		while (true) {
			System.out.println("Enter your Aadhar Card Number");
			String adharNo = sc.next();

			long adharN = Long.parseLong(adharNo);

			int count = 0;

			while (adharN != 0) {
				count++;

				adharN = adharN / 10;
			}

			if (count == 12) {
				account.setAdharNo(adharNo);
				System.out.println("Aadhar number is successfully saved");
				break;
			} else {
				System.out.println("Enter valid 12 digit Aadhar Number");
			}
		}

		while (true) {
			System.out.println("Enter your Gender");
			String gender = sc.next();

			if (gender.equalsIgnoreCase("Male") || gender.equalsIgnoreCase("Female") && gender != null) {
				account.setGender(gender);
				System.out.println("Gender successfully saved");
				break;
			} else {
				System.out.println("Enter your valid Gender(Male or Female)");
			}
		}

		while (true) {
			System.out.println("Enter your Age");
			int age = sc.nextInt();

			if (age >= 18) {
				account.setAge(age);
				System.out.println("Age is succeessfully saved");
				break;
			} else {
				System.out.println("You are age must be 18");
			}
		}

		while (true) {
			System.out.println("Please enter your Bank Deposit Amount");
			double balance = sc.nextDouble();

			if (balance >= 1000) {
				account.setBalance(balance);
				break;
			} else {
				System.out.println("Minimum Bank Deposite Amount should be 1000");
			}
		}

		System.out.println("Account Succeefully created");

	}

	public void displayAllDetails() {

		System.out.println("Acconut Number: " + account.getAccNo());
		System.out.println("Account Holder Name: " + account.getName());
		System.out.println("Mobile Number: " + account.getMobNo());
		System.out.println("Aadhar Number: " + account.getAdharNo());
		System.out.println("Gender: " + account.getGender());
		System.out.println("Age: " + account.getAge());
		System.out.println("Account Balance: " + account.getBalance());

	}

	public void depositeMoney() {
		System.out.println("Enter your Credit Amount (between 500 to 100000)");
		double deposite = sc.nextDouble();

		if (deposite >= 500 && deposite <= 100000) {

			double creditedAmount = deposite + account.getBalance();

			account.setBalance(creditedAmount);

			// account.setBalance(deposite + account.getBalance());

			System.out.println(deposite + " : Amount Credited Successfully, " + " Your Account Balance is: " + account.getBalance());

		} else {
			System.out.println("Please enter valid amount (between 500 to 100000)");
			depositeMoney();
		}

	}

	public void withdrawal() {
		System.out.println("Enter amount to Withdrawl (between 500 to 10000)");
		double withdrawal = sc.nextDouble();

		if (withdrawal < 500 || withdrawal > 10000) {
			System.out.println("Please enter Valid amount (between 500 to 10000)");
			withdrawal();
		} else {
			if (withdrawal >= (account.getBalance()-1000)) {// 1000 is account deposit amount
				System.out.println("Insufficient Balance, Your current Balance is : " + account.getBalance());
				withdrawal();
			} else {
				account.setBalance((account.getBalance() - withdrawal));
				System.out.println(withdrawal + " : withdrawal successfully, your current balance is : " + account.getBalance());
			}
		}

	}

	public void balanceCheck() {
		
		System.out.println(account.getName() + "'s account balance is: " + account.getBalance());

	}

}
