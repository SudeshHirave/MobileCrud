package com.jsp.mobilecrud;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class MobileRepo {
	static Connection conn;
	static Scanner sc = new Scanner(System.in);
	
	static {
		try {
			Class.forName("org.postgresql.Driver");
			
			String url = "jdbc:postgresql://localhost:5432/mobile";
			String user = "postgres";
			String pass = "root";
			
			conn = DriverManager.getConnection(url,user,pass);
			
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public static void mobileInsert() {
		String sql = "INSERT INTO mobilecrud VALUES(?,?,?,?,?,?,?)";
		try {
			PreparedStatement st = conn.prepareStatement(sql);
			
			System.out.println("Enter Imei:");
			String imeiNumber = sc.next();
			System.out.println("Enter Id:");
			int id = sc.nextInt();
			System.out.println("Enter brand:");
			String brand= sc.next();
			System.out.println("Enter os:");
			String operatingSystem = sc.next();
			System.out.println("Enter storage:");
			int storageGb = sc.nextInt();
			System.out.println("Enter is5g true or false:");
			boolean has5g = sc.nextBoolean();
			System.out.println("Enter pice:");
			double price = sc.nextDouble();
			
			st.setString(1,imeiNumber);
			st.setInt(2,id);	
			st.setString(3,brand);	
			st.setString(4,operatingSystem);	
			st.setInt(5,storageGb);	
			st.setBoolean(6,has5g);	
			st.setDouble(7,price);	
			
			st.execute();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public static void mobileUpdate() {
		String sql = "UPDATE mobilecrud SET storage_gb = ? WHERE id = ?";
		try {
			PreparedStatement ps = conn.prepareStatement(sql);
			
			System.out.println("Enter sotrage update:");
			int storage = sc.nextInt();
			System.out.println("Enter Id(which is to be updated):");
			int id = sc.nextInt();
			
			ps.setInt(1,storage);
			ps.setInt(2,id);	

			ps.execute();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	
	public static void mobileFetch() {
		String sql = "SELECT * FROM mobilecrud ORDER BY ID ASC";
		try {
			PreparedStatement ps = conn.prepareStatement(sql);
			
			ps.execute();
			ResultSet rs = ps.getResultSet();
			System.out.println("id | imei | brand | os | storage | is5g | price");
			while(rs.next()) {
				System.out.print(rs.getString(1) + "|");
				System.out.print(rs.getInt(2) + "|");
				System.out.print(rs.getString(3) + "|");
				System.out.print(rs.getString(4) + "|");
				System.out.print(rs.getInt(5) + "|");
				System.out.print(rs.getBoolean(6) + "|");
				System.out.print(rs.getDouble(7) + "|");
				System.out.println();
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public static void deleteMobile() {
		try {
			String sql = "DELETE FROM mobilecrud WHERE id=?";
			
			PreparedStatement ps = conn.prepareStatement(sql);
			
			System.out.println("Enter the Id :");
			int id = sc.nextInt();
			ps.setInt(1, id);
			ps.execute();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}
}
