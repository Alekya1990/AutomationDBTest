package com.dbtest;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import org.junit.Test;

public class InsertDataToDBTest {
    @Test
    public void insertingData() throws Exception
    {
        Connection con=null;
String dbURL="jdbc:mysql://localhost:3306/automationtesting?useSSL=true";
String driver="com.mysql.cj.jdbc.Driver";
String userName="root";
String password="1234";
Class.forName(driver).newInstance();
con=DriverManager.getConnection(dbURL,userName,password);
System.out.println("Connection Established successfully");
PreparedStatement ps=con.prepareStatement("INSERT INTO automationtesting.credentials(Id,UserName,Password,DateCreated,NoOfAttempts,Result) VALUES(107,'DemoUser','p@$$','1990-08-30',17,'Fail')");
   ps.executeUpdate();
   con.close();


}


}
