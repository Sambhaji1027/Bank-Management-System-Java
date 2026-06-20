package com.braindata.bankmanagement.client;

import com.braindata.bankmanagement.serviceImpl.*;
import com.braindata.bankmanagement.service.*;
import java.util.Scanner;

public class BankManagementSystem {

	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		Rbi rbi = new Sbi();
		
		while(true) {
			System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
			System.out.println("1. Create Account");
			System.out.println("2. Display Account Details");
			System.out.println("3. Deposit Money");
			System.out.println("4. Withdraw Money");
			System.out.println("5. Check Balance");
			System.out.println("6. Exit");
			System.out.print("Enter choice: ");
			
			
			int choiceNumber = sc.nextInt();
			
			switch (choiceNumber) {
			case 1 : rbi.createAccount();
						break;
			case 2 : rbi.displayAllDetails();
						break;
			case 3 : rbi.depositeMoney();
						break;
			case 4 : rbi.withdrawal();
						break;
			case 5 : rbi.balanceCheck();
						break;
			case 6 : System.out.println("Thank you for using banking systems");
						sc.close();
						System.exit(0);
			default :
				System.out.println("Enter Valid Input");
			}
		}
		
		
//		rbi.createAccount();
//		
//		rbi.displayAllDetails();
//		
//		rbi.depositeMoney();
//		
//		rbi.withdrawal();
//		
//		rbi.balanceCheck();

	}

}

