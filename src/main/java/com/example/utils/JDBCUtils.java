package com.example.utils;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

	public class JDBCUtils {
	    private static String URL;
	    private static String USER;
	    private static String PASSWORD;
	    private static String DRIVER;

	    static {
	    	try {
				//1.讀取jdbc.properties
				Properties ps = new Properties();
				InputStream is = JDBCUtils.class.getClassLoader().getResourceAsStream("jdbc.properties");
				ps.load(is);
				
				URL = ps.getProperty("url");
				USER = ps.getProperty("username");
				PASSWORD = ps.getProperty("password");
				
				//2.載入驅動
				DRIVER = ps.getProperty("driverClassName");
				Class.forName(DRIVER);
			} catch (Exception e) {
				e.printStackTrace();
			}
	    }
	    public static Connection getConnection() throws Exception{
	    	return DriverManager.getConnection(URL, USER, PASSWORD);
	    }
	}
