package com.smirti.MavenProject.utilities;
import java.net.URL;
import java.sql.*;

public class DBconfig {

private static final String DB_Name="userDemo";
private static final String URL ="jdbc:mysql://localhost:3306/"+DB_Name;
private static final String BASE_URL="jdbc:mysql://localhost:3306";
private static final String USERNAME ="root";
private static final String PASSWORD ="";


public static Connection getDbConnection() throws SQLException, ClassNotFoundException{
//    Connection connection = DriverManager.getConnection(URL,USERNAME,PASSWORD);
//    return connection;
      return DriverManager.getConnection(URL,USERNAME,PASSWORD);

}

public static void initializedDatabase(){
    try(Connection conn = DriverManager.getConnection(BASE_URL,USERNAME,PASSWORD);
        Statement stm = conn.createStatement()){
        stm.executeUpdate("CREATE DATABASE IF NOT EXISTS "+DB_Name);
        stm.execute("USE " +DB_Name);
        stm.executeUpdate("Create Table if not EXISTS userInfo("+
                "id int AUTO_INCREMENT PRIMARY KEY, "+
                "name VARCHAR(100) NOT NULL, "+
                "address VARCHAR(100) NOT NULL"+")");
        System.out.println("Database and table ready");
    }catch(SQLException e){

        System.out.println("BD  error: "+ e.getMessage());



    }

}









}
