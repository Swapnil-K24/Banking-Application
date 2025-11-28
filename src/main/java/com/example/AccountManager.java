package com.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class AccountManager {
	
	private Connection con;
	private Scanner sc;
	
	AccountManager(Connection con, Scanner sc) {
		this.con = con;
		this.sc = sc;
	}
	
	
	public void credit_money(long account_number) throws SQLException {
		
		System.out.print("Enter Amount : ");
		double amount = sc.nextDouble();
		System.out.print("Enter Security Pin : ");
		String security_pin = sc.next();
		
		try {
			con.setAutoCommit(false);
			if(account_number != 0) {
				String sql = "SELECT * FROM Accounts WHERE account_number=? AND security_pin=?";
				PreparedStatement pstm = con.prepareStatement(sql);
				pstm.setLong(1, account_number);
				pstm.setString(2, security_pin);
				ResultSet resultSet = pstm.executeQuery();
				
				if(resultSet.next()) {
					String credit_query = "UPDATE Accounts SET balance = balance + ? WHERE account_number=?";
					PreparedStatement pstm1 = con.prepareStatement(credit_query);
					pstm1.setDouble(1, amount);
					pstm1.setLong(2, account_number);
					int rowsAffected = pstm1.executeUpdate();
					
					if(rowsAffected > 0) {
						System.out.println("Rs " + amount + " credit successfully...");
						con.commit();
						con.setAutoCommit(true);
						return;
					}
					else {
						System.out.println("Transaction failed...");
						con.rollback();
						con.setAutoCommit(true);
					}
				}
				else {
					System.out.println("Invalid Pin...");
				}
			}
		}
		catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		
	}
	
	
	
	
	public void debit_money(long account_number) throws SQLException {
		
		System.out.print("Enter Amount : ");
		double amount = sc.nextDouble();
		System.out.print("Enter Security Pin : ");
		String security_pin = sc.next();
		
		try {
			con.setAutoCommit(false);
			if(account_number != 0) {
				String sql = "SELECT * FROM Accounts WHERE account_number=? AND security_pin=?";
				PreparedStatement pstm = con.prepareStatement(sql);
				pstm.setLong(1, account_number);
				pstm.setString(2, security_pin);
				ResultSet resultSet = pstm.executeQuery();
				
				if(resultSet.next()) {
					double current_balance = resultSet.getDouble("balance");
					
					if(amount <= current_balance) {
						String debit_query = "UPDATE Accounts SET balance = balance - ? WHERE account_number=?";
						PreparedStatement pstm1 = con.prepareStatement(debit_query);
						pstm1.setDouble(1, amount);
						pstm1.setLong(2, account_number);
						int rowsAffected = pstm1.executeUpdate();
						
						if(rowsAffected > 0) {
							System.out.println("Rs " + amount + " debited successfully...");
							con.commit();
							con.setAutoCommit(true);
							return;
						}
						else {
							System.out.println("Transaction failed...");
							con.rollback();
							con.setAutoCommit(true);
						}						
					}
					else {
						System.out.println("Insufficient Balance...");
					}
				}
				else {
					System.out.println("Invalid Pin...");
				}
			}																							
		}
		catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		
	}
	
	
	
	
	public void transfer_money(long sender_account_number) throws SQLException {
		
		System.out.print("Enter Receriver Account Number : ");
		long receiver_account_number = sc.nextLong();
		System.out.print("Enter Amount : ");
		double amount = sc.nextDouble();
		System.out.print("Enter Security Pin :");
		String security_pin = sc.next();
		
		try {
			con.setAutoCommit(false);
			
			if(sender_account_number!=0 && receiver_account_number!=0) {
				String sql = "SELECT * FROM Accounts WHERE account_number=? AND security_pin=?";
				PreparedStatement pstm = con.prepareStatement(sql);
				pstm.setLong(1, sender_account_number);
				pstm.setDouble(2, amount);
				ResultSet resultSet = pstm.executeQuery();
				
				if(resultSet.next()) {
					double current_balance = resultSet.getDouble("balance");
					
					if(amount <= current_balance) {
						String debit_money = "UPDATE Accounts SET balance = balance - ? WHERE account_number=?";
						String credit_money = "UPDATE Accounts SET balance = balance + ? WHERE account_numnber=?";
						
						PreparedStatement cpstm = con.prepareStatement(credit_money);
						PreparedStatement dpstm = con.prepareStatement(debit_money);
						
						dpstm.setDouble(1, amount);
						dpstm.setLong(2, receiver_account_number);
						
						cpstm.setDouble(1, amount);
						cpstm.setLong(2, sender_account_number);
						
						int rowsAffected1 = dpstm.executeUpdate();
						int rowsAffected2 = cpstm.executeUpdate();
						
						if(rowsAffected1>0 && rowsAffected2>0) {
							System.out.println("Transaction successful...");
							System.out.println("Rs " + amount + " transferred successfully...");
							con.commit();
							con.setAutoCommit(true);
							return;
						}
						else {
							System.out.println("Transaction Failed...");
							con.rollback();
							con.setAutoCommit(true);
						}
					}
					else {
						System.out.println("Insufficient Balance...");
					}
				}
				else {
					System.out.println("Invalid Pin...");
					System.out.println("Please enter a correct pin...");
				}
			}
			else {
				System.out.println("Invalid Account Number...");
			}
		}
		catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		con.setAutoCommit(true);
	}
	

	
	
	public void getBalance(long account_number) {
		
		System.out.print("Enter Security Pin : ");
		String security_pin = sc.next();
		
		try {
			String sql = "SELECT balance FROM Accounts WHERE account_number=? AND security_pin=?";
			PreparedStatement pstm = con.prepareStatement(sql);
			pstm.setLong(1, account_number);
			pstm.setString(2, security_pin);
			ResultSet resultSet = pstm.executeQuery();
			
			if(resultSet.next()) {
				double balance = resultSet.getDouble("balance");
				System.out.println("Balance : " + balance);
			}
			else {
				System.out.println("Invalid Pin...");
			}
		}
		catch (SQLException e) {
			System.out.println(e.getMessage());
		}
	}
}
