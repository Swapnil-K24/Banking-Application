package com.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class BankingApp {

	private static final String url = "jdbc:mysql://localhost:3306/bankingsystem";
	private static final String username = "root";
	private static final String password = "Swapnil@241101";
	
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver loaded successfully...");
		}
		catch (ClassNotFoundException e) {
			System.out.println(e.getMessage());
		}
		
		try {
			Connection con = DriverManager.getConnection(url, username, password);
			System.out.println("Connection established successfully...");
			
			Scanner sc = new Scanner(System.in);
			
			User user = new User(con, sc);
			Accounts account = new Accounts(con, sc);
			AccountManager accountManager = new AccountManager(con, sc);
			
			String email;
			long account_number;
			
			while(true) {
				System.out.println("Welcome to Bank Management System");
				System.out.println();
				System.out.println("1. Register");
				System.out.println("2. Login");
				System.out.println("3. Exit");
				
				System.out.print("Enter your choice : ");
				int choice = sc.nextInt();
				
				switch (choice) {
				case 1: 
					user.register();
					break;
				
				case 2:
					email = user.login();
					if(email != null) {
						System.out.println("User Logged In");
						System.out.println();
						System.out.println();
						if(!account.account_exist(email)) {
							System.out.println("1. Open a new bank account");
							System.out.println("2. Exit");
							System.out.print("Enter your chooice : ");
							int userChoice = sc.nextInt();
							
							if(userChoice == 1) {
								account_number = account.open_account(email);
								System.out.println("Account created successfully...");
								System.out.println("Your account number is " + account_number);
							}
							else {
								break;
							}
						}
						
						account_number = account.getAccount_number(email);
						int choice1 = 0;
						
						while(choice1!=5) {
							System.out.println("1. Debit Money");
							System.out.println("2. Credit Money");
							System.out.println("3. Transfer Money");
							System.out.println("4. Check Money");
							System.out.println("5. Exit");
							
							System.out.print("Enter your choice : ");
							int choice2 = sc.nextInt();
							
							switch(choice2) {
								case 1:
									accountManager.debit_money(account_number);
									break;
								
								case 2:
									accountManager.credit_money(account_number);
									break;
									
								case 3:
									accountManager.transfer_money(account_number);
									break;
									
								case 4:
									accountManager.getBalance(account_number);
									break;
									
								case 5:
									break;
									
								default:
									System.out.println("Enter a valid chice...");
									break;
							}
						}
					}
					else {
						System.out.println("Incorrect Email or Password...");
					}
					break;
					
				case 3:
					System.out.println("Thank you for using bank management system...");
					System.out.println("Existing system...");
					return;
					
				default:
					System.out.println("Enter a valid choice");
					break;
				}
				
			}
			
		}
		catch (SQLException e) {
			System.out.println(e.getMessage());
		}
	}
}
