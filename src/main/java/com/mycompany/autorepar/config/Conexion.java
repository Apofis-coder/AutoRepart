package com.mycompany.autorepar.config;

import com.sun.jdi.connect.spi.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Conexion {
	java.sql.Connection conn;
	String bd = "AutoRepar";
	String url = "jdbc:mysql://localhost:3306/AutoRepar";
	String user = "root";
	String password = "";
	String drive ="com.mysql.cj.jdbc.Driver";
	public Conexion() {}
	
	public java.sql.Connection getConexion(){
		try {
			Class.forName(drive);
			conn = DriverManager.getConnection(url+bd,user,password);
		} catch (ClassNotFoundException | SQLException ex) {
			Logger.getLogger(Conexion.class.getName()).log(Level.SEVERE,null, ex);
		}
		return conn;
	}
}
