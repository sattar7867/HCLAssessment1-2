package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;
import java.sql.*;

public class JDBCConnection extends IOException {
    public static void main(String[] args) throws SQLException {
        String host = "localhost";
        String port = "3306";
        Connection con = DriverManager.getConnection("jdbc:mysql://" + host + ":" + port + "/HCLTech", "root", "root");
        Statement s = con.createStatement();
        ResultSet rs = s.executeQuery("select * from gitcredentials where git_username='shivak125025@gmail.com'");
        while (rs.next()) {
            WebDriver driver;
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            driver.get("https://www.github.com/login");
            driver.findElement(By.id("login_field")).sendKeys(rs.getString("git_username"));
            driver.findElement(By.id("password")).sendKeys(rs.getString("password_encrypted"));
            driver.findElement(By.name("commit")).submit();
            System.out.println(rs.getString("git_username"));
            System.out.println(rs.getInt("password_encrypted"));

        }
    }

}