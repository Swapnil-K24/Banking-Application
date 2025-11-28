package com.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class User {

	private Connection con;
	private Scanner sc;
	
	public User(Connection con, Scanner sc) {
		this.con = con;
		this.sc = sc;
	}
	
	public void register() {
		
		System.out.print("Full Name : ");
		String full_name = sc.next();
		System.out.print("Email : ");
		String email = sc.next();
		System.out.print("Password : ");
		String password = sc.next();
		
		if(user_exist(email)) {
			System.out.println("User alreadt exists for this email address...");
			return;
		}
		
		String sql = "INSERT INTO User(full_name, email, password) VALUES (?, ?, ?)";
		
		try {
			PreparedStatement pstm = con.prepareStatement(sql);
			pstm.setString(1, full_name);
			pstm.setString(2, email);
			pstm.setString(3, password);
			
			int affectedRows = pstm.executeUpdate();
			if(affectedRows > 0) {
				System.out.println("Registration successfull...");
			}
			else {
				System.out.println("Registration failed...");
			}
		}
		catch (SQLException e) {
			System.out.println(e.getMessage());
		}
	}

	
	
	
	public String login() {
		
		System.out.print("Email : ");
		String email = sc.next();
		System.out.print("Password : ");
		int password = sc.nextInt();
		
		String sql = "SELECT * FROM User WHERE email =? AND password =?";
		
		try {
			PreparedStatement pstm = con.prepareStatement(sql);
			pstm.setString(1, email);
			pstm.setInt(2, password);
			ResultSet resultSet = pstm.executeQuery();
			if(resultSet.next()) {
				return email;
			}
			else {
				return null;
			}
		}
		catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		return null;
	}
	
	
	
	private boolean user_exist(String email) {
		
		String sql = "SELECT * FROM User WHERE email = ?";
		
		try {
			PreparedStatement pstm = con.prepareStatement(sql);
			pstm.setString(1, email);
			ResultSet resultSet = pstm.executeQuery();
			if(resultSet.next()) {
				return true;
			}
			else {
				return false;
			}
		}
		catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		return false;
	}
}
