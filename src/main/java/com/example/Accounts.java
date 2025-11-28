package com.example;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Accounts {
	
	private Connection con;
	private Scanner sc;
	
	Accounts(Connection con, Scanner sc) {
		this.con = con;
		this.sc = sc;
	}
	
	
	public long open_account(String email) {
		
		if(!account_exist(email)) {
			
			String sql = "INSERT INTO Accounts(account_number, full_name, email, balance, security_pin) VALUES (?, ?, ?, ?, ?)";
			
			System.out.print("Enter Full Name : ");
			String full_name = sc.nextLine();
			sc.nextLine();
			System.out.print("Enter Initial Amount : ");
			double balance = sc.nextDouble();
			System.out.print("Enter Security Pin : ");
			String security_pin = sc.next();
			sc.nextLine();
			
			try {
				long account_number = generateAccountNumber();
				PreparedStatement pstm = con.prepareStatement(sql);
				pstm.setLong(1, account_number);
				pstm.setString(2, full_name);
				pstm.setString(3, email);
				pstm.setDouble(4, balance);
				pstm.setString(5, security_pin);
				
				int rowsAffected = pstm.executeUpdate();
				if(rowsAffected > 0) {
					return account_number;
				}
				else {
					throw new RuntimeException("Account creation failed...");
				}
				
			}
			catch (SQLException e) {
				System.out.println(e.getMessage());
			}
		}
		throw new RuntimeException("Account already exist...");
	}
	

	
	public long getAccount_number(String email) {
		
		String sql = "SELECT account_number FROM Accounts WHERE email = ?";
		try {
			PreparedStatement pstm = con.prepareStatement(sql);
			pstm.setString(1, email);
			ResultSet resultSet = pstm.executeQuery();
			if(resultSet.next()) {
				return resultSet.getLong("account_number");
			}
		}
		catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		throw new RuntimeException("Account number does not exist...");
	}
	
	

	private long generateAccountNumber() {
		String sql = "SELECT account_number FROM Accounts ORDER BY account_number DESC LIMIT 1";
		try {
			Statement stm = con.createStatement();
			ResultSet resultSet = stm.executeQuery(sql);
			if(resultSet.next()) {
				long last_account_number = resultSet.getLong("account_number");
				return last_account_number+1;
			}
			else {
				return 10000100;
			}
		}
		catch (SQLException e) {											
			System.out.println(e.getMessage());
		}
		return 10000100;
	}

	

	public boolean account_exist(String email) {
		
		String sql = "SELECT account_number FROM Accounts WHERE email = ?";
		
		try {
			PreparedStatement pstm = con.prepareStatement(sql);
			pstm.setString(1, email);
			ResultSet resultSet = pstm.executeQuery();
			return resultSet.next();
		}
		catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		return false;
	}
	
	
}
