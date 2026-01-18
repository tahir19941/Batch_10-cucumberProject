package dataReader;

import config.BaseClass;
import org.testng.annotations.Test;

import java.sql.*;
@Test
public class DatabaseDataReader {
// we use three interface
    // 1. connection interface 2.resultset interface 3. statement interface

    public void mySQLConnection() throws SQLException {
        //BaseClass.loadEnv();

        Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/hr", "root", "Fahid1994@");
        if (connection.isClosed()) {
            System.out.println(" we are not in database");
        }
        else {
            System.out.println(" we are in database");
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("select * from employees where employee_id= 102;");

            while (resultSet.next()) {
                System.out.println(resultSet.getInt("EMPLOYEE_ID"));
                System.out.println(resultSet.getString("FIRST_NAME"));
                System.out.println(resultSet.getString("LAST_NAME"));
            }
        }
    }





}
