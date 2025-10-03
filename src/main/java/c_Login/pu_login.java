package c_Login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import d_Utilities.ConfigReader1;

public class pu_login
{

public WebDriver driver;

public  pu_login(WebDriver driver)
{
this.driver= driver;
}

//Enter UserName in ConfigureFile 
public void Enterusername()
{
String username = ConfigReader1.getProperty("username");
driver.findElement(By.id("yourUsername")).click();
driver.findElement(By.id("yourUsername")).sendKeys(username);
System.out.println("Username Entered");
}

//Enter Password In ConfigureFile 
public void Enterpassword() 
{
String Password = ConfigReader1.getProperty("password");
driver.findElement(By.id("yourPassword")).click();
driver.findElement(By.id("yourPassword")).sendKeys(Password);	
System.out.println("Password Entered");	
}

//Click Login
public void clickLogin()
{
driver.findElement(By.id("btnLogin")).click();
System.out.println("login clicked");
	
}









}