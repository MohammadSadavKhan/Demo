package com.example.demo1.exception;

import java.sql.Connection;
import java.sql.DriverManager;

public class ClassNotFoundException {

	public static void main(String[] args) {
		
		System.out.println("---------------------------");
		
		Connection con = null;
        
        try {
        	Class.forName("com.sql.cj.jdbc.Driver");
        	
        	con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/test?serverTimezone=UTC",
                    "root", "admin");
        	
        	System.out.println(con);
        }
        catch (Exception e) {
        	e.printStackTrace();
        }
        finally {
			System.out.println("Finally block always execute..");
		}
	}
}