package test_Runner;

import java.io.IOException;
import java.net.MalformedURLException;

import org.testng.SkipException;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import c_Login.pu_login;
import d_Utilities.ConfigReader1;
import d_Utilities.Screenshot;
import e_automation_Scripts.Dataproviders;
import e_automation_Scripts.DownloadTR_PDF;
import e_automation_Scripts.Home_Page;
import e_automation_Scripts.ReadDataFromPDF;
import e_automation_Scripts.Supplementary_comparision;
import test_Base.Baseclass_Test;


public class test_Runner extends Baseclass_Test 
{
	

@SuppressWarnings("unused")
private static boolean atktEncountered = false;

	

@Test(priority = 1)
public void Logintest() 
{
	
	
// Login Test	
Test = Extent.createTest("Login Test");
pu_login login = new pu_login(driver);
Test.log(Status.INFO, "Starting login test");
atktEncountered = false;

try 
{
ExtentTest node1 = Test.createNode("Enter Username");
node1.info("Entering username");
//UserName	
login.Enterusername();
node1.pass("Username entered successfully");

			
ExtentTest node2 = Test.createNode("Enter PassWord");
node2.info("Entering password");
//Password
login.Enterpassword();
node2.pass("Password entered Sucessfully");
			
ExtentTest node3 = Test.createNode("Click Login");
node3.info("clicking Login button");
//login
login.clickLogin();
node3.pass("Login Succesful");
} 
catch (Exception e) 
{    
Test.log(Status.FAIL, " Login Test Failed: " + e.getMessage());
Screenshot.TakeScreenshot(driver, "Login Failed");
throw e;
}
}

@Test(priority = 2)
public void HomepageTest()
{
//home Page Test	
Test = Extent.createTest("Home Page Test");
Home_Page Home = new Home_Page(driver);
Test.log(Status.INFO, "Starting HomePage test");
atktEncountered = false;

try
{
Test = Extent.createTest("Home page Test");
Test.log(Status.INFO, "Starting Home page test");
Home.clickReports(Test);
System.out.println("Report Clicked");	
}
catch(Exception e)
{
Test.log(Status.FAIL, "Home page test Failed  : " + e.getMessage());
Screenshot.TakeScreenshot(driver, "Home Page Test Failed");
throw e;
	
}	
}
@Test(priority = 3,dataProvider = "Tabulation Register", dataProviderClass = Dataproviders.class, enabled = true)
public void ReportSelection(String Exammonth, String ExamYear, String Collegename, String BranchName,String Regulation, String semester, String examType,String storage ) throws InterruptedException, MalformedURLException, IOException 
{
try
{
// Example-choose Report Type and Action Type For Choosing Semesterly And Tabulation Button.
Home_Page Home = new Home_Page(driver);

// Choose Report type And Action Type Through Config Properties
String reporttype = ConfigReader1.getProperty("reporttype");
String ActionType = ConfigReader1.getProperty("ActionType");

//pass the Arguments Through Excel FILE 
Home.selectReportType(reporttype, Exammonth, ExamYear, Collegename, BranchName, Regulation, semester, examType,ActionType, Test);
Test.log(Status.PASS, "REPORT SELECTION SUCCESSFUL");
}
catch(Exception e)
{
Test.log(Status.FAIL, "Fail to choose Report type and Action type : " + e.getMessage());
Screenshot.TakeScreenshot(driver, "Reort Selection Test Failed");
throw e;	
}
Test = Extent.createTest("Download Report Card Test");
Test.log(Status.INFO, "Starting Repor card test");	
try
{
DownloadTR_PDF Download = new DownloadTR_PDF(driver);
Download.DownloadReportCard(Test);	
}
catch(Exception e)
{
Test.log(Status.FAIL, "Fail to dowmload the TR: " + e.getMessage());
Screenshot.TakeScreenshot(driver, "TR download Failed");
throw e;	
}
Test = Extent.createTest("Vaildation Test");	
Test.log(Status.INFO, "Starting Exract Test ");
//System.out.println(storage);

if (examType.equals("Main") && (storage.equals("0.0"))) 
{
ReadDataFromPDF pdf = new ReadDataFromPDF(driver);
String CourseName=ConfigReader1.getProperty("CourseName");
Test.log(Status.INFO, "choose course name");
System.out.println(CourseName);
Test.log(Status.INFO, CourseName);
pdf.CourseType(CourseName, Test, storage);
}
else if (examType.equals("ATKT") && (storage.equals("0.0")))
{
atktEncountered = true;
Supplementary_comparision PDF = new Supplementary_comparision(driver);
String CourseName=ConfigReader1.getProperty("CourseName");
Test.log(Status.INFO, "choose course name");
System.out.println(CourseName);
Test.log(Status.INFO, CourseName);
PDF.CourseType(CourseName, Test, storage);
}
else if((examType.equals("Main") && (storage.equals("old"))))
{
atktEncountered = true;
Supplementary_comparision PDF = new Supplementary_comparision(driver);
String CourseName=ConfigReader1.getProperty("CourseName");
Test.log(Status.INFO, "choose course name");
System.out.println(CourseName);
Test.log(Status.INFO, CourseName);
PDF.CourseType(CourseName, Test, storage);
}
else if (examType.equals("ATKT") && (storage.equals("New")))
{
atktEncountered = true;
Supplementary_comparision PDF = new Supplementary_comparision(driver);
String CourseName=ConfigReader1.getProperty("CourseName");
Test.log(Status.INFO, "choose course name");
System.out.println(CourseName);
Test.log(Status.INFO, CourseName);
PDF.CourseType(CourseName, Test, storage);
}

}

@Test(priority = 4, enabled = false)
public void Comparision() 
{
if (!atktEncountered)
{
Test = Extent.createTest("Comparision of Old and New ATKT TR");
Test.log(Status.SKIP, "Skipped: No ATKT data processed");
throw new SkipException("Skipped - ATKT block not executed");
}
Test = Extent.createTest("Comparision of Old and New ATKT TR");
e_automation_Scripts.SubjectComparision test = new e_automation_Scripts.SubjectComparision(driver);
test.compareResults(Test);

}




	
}




