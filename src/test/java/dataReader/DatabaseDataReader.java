package dataReader;

import config.BaseClass;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import java.io.IOException;
import java.sql.*;



public class DatabaseDataReader {

// We use three interfaces -- 1. Connection Interface 2. Statement interface 3. ResultSet Interface

    public void mySQLConnection() throws SQLException, IOException {

        Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/hr", "root", "Saifan@67");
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
                String firstName = resultSet.getString("FIRST_NAME");
                BaseClass.getDriver().findElement(By.xpath("")).sendKeys(firstName);
            }
        }
    }

}
