package com.dbtest;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import org.junit.Test;
public class QueryDataFromMySQLTest {

    //public static void main(String[] args) throws Exception
    @Test
   public void dbTest() throws Exception
    {

        System.out.println("Program Started");
Connection con=null;
String dbURL="jdbc:mysql://localhost:3306/automationtesting?useSSL=true";
String driver="com.mysql.cj.jdbc.Driver";
String userName="root";
String password="1234";
Class.forName(driver).newInstance();
con=DriverManager.getConnection(dbURL,userName,password);
System.out.println("Connection Established successfully");
Statement stmt=con.createStatement();
ResultSet rs=stmt.executeQuery("SELECT * FROM automationtesting.credentials");
while(rs.next())
{
System.out.println("UserName: "+rs.getString("username")+ " "+ " Password:   "+rs.getString("password")+ "  "+"DateCreated:   "+rs.getString("datecreated"));
}

    }
}
