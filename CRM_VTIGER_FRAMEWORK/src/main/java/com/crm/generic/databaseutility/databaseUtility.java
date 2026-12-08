package com.crm.generic.databaseutility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.protocol.Resultset;
import com.mysql.jdbc.Driver;

public class databaseUtility {
	Connection con;

	public void getConnection() {
		//String url, String username, String password
		try {
			Driver driver = new Driver();
			DriverManager.registerDriver(driver);
//			con = DriverManager.getConnection(url, username, password);
		} catch (Exception e) {
		}
	}

	public void closeDbConnection() throws SQLException {
		con.close();
	}

	public Resultset ExcecuteSelectQuery(String query)  {
		ResultSet result=null;
		try {
			Statement stat= con.createStatement();		
			 result= stat.executeQuery(query);
		}catch (Exception e) {}
		return (Resultset) result;
		
	}

//	public int ExcecuteNonSelectQuery(String query) {
//
//		int result=0;
//		try {
//			Statement stat= con.createStatement();		
//			 result= stat.executeQuery(query);
//		}catch (Exception e) {}
//		return result;
//		
//	}
	}

