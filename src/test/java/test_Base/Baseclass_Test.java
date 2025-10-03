package test_Base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import b_launchsite.pu_sitelaunch;
import d_Utilities.ConfigReader1;
import d_Utilities.ExtendReports;

public class Baseclass_Test 
{

// driver initialization
public  WebDriver driver;
protected static ExtentReports Extent;
protected static ExtentTest Test;

//object creation for launch site to call the browser and URL;
pu_sitelaunch launchsite = new pu_sitelaunch();

//it is one time global setup for both browser and launch site;
@BeforeSuite
public void GlobalSetup() throws InterruptedException
{
	
//load properties
ConfigReader1.loadproperties();
		
//Read values from Configure 
String Browsername = ConfigReader1.getProperty("browser");
String Url = ConfigReader1.getProperty("url");
	     
//launch application site 
driver= launchsite.Goto(Browsername, Url);
System.out.println("✅ Setup complete. Application launched in: " + Browsername);

	    
}

@BeforeSuite
public void SetupReport() 
{
	
 Extent = ExtendReports.getinstane();
	 
	
}

//TearDown Process 
@AfterSuite 
public void Teardown() 
{
if(driver!=null)
	
{
		
driver.quit();
System.out.println("🧹 Browser closed. Teardown complete.");
		 
 }
	 
 }
@AfterSuite 

public void ReportTeardown()
{
	Extent.flush(); 
	
}
		


}
