package e_automation_Scripts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import d_Utilities.Screenshot;

public class Home_Page 
{

public WebDriver driver;
public WebDriverWait wait; 
public WebElement Reports;
public WebElement Yearly;
public WebElement Semesterly;
	
	
public Home_Page(WebDriver driver) 
{
this.driver=driver;
 wait = new WebDriverWait(driver, Duration.ofSeconds(30));	
 
}

//Report Click	
public void clickReports(ExtentTest Test) 
{	
try 
{
			
ExtentTest node1 = Test.createNode("Report Clcik");
Reports=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Reports']")));
node1.info("clicking Reports");
Reports.click();
node1.pass("Report Card clicked Successful");

}
catch (Exception e) 
{
Test.log(Status.FAIL, "Report card Failed to Click " + e.getMessage());
Screenshot.TakeScreenshot(driver,"Report Click Failed");
throw e; 	
}		
}

//Select Yearly
public void ClickYearly() 
{	
Yearly=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Yearly']")));
Yearly.click();		
}

// Select Semesterly 
public void ClickSemesterly() 
{   	
Semesterly=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Semesterly']")));
Semesterly.click();
}

//Select the Report Type Using Config Properties 
public void selectReportType(String reporttype,String Exammonth,String ExamYear,String Collegename,String BranchName ,String Regulation,String semester,String examType,String ActionType,ExtentTest Test) throws InterruptedException 
{
try 
{
ExtentTest node4 = Test.createNode("Report-Type Selection**Yearly/semesterly**");	
    
if (reporttype.equalsIgnoreCase("Yearly"))
{
    		 
try
{
node4.info("clicking Yearly button");
ClickYearly();
node4.pass("yearly button clicked Sucessful");
System.out.println("clicked Yearly");
node4.info("Yearly Runflow Started successful");
new Yearly(driver).YearlyRunFlow(Exammonth, ExamYear, Collegename, BranchName , Regulation, semester, examType,Test);	
new Yearly(driver).ChooseReportType(ActionType,node4);
}
catch (Exception e) 
{
Test.log(Status.FAIL, "Fail to Click Yearly Button : " + e.getMessage());
Screenshot.TakeScreenshot(driver,"Yearly button Fail to click");
throw e; 		
}
} 
else if (reporttype.equalsIgnoreCase("Semesterly"))
{
try
{
node4.info("clicking semesterly button");
ClickSemesterly();
node4.pass("semesterly button clicked Sucessful");
System.out.println("clicked Semsterly");
node4.info("Semsterly Runflow Started successful");
new Semesterly(driver).SemesterlyRunFlow(Collegename,Exammonth,ExamYear,BranchName,semester,Regulation,examType, Test);
new Semesterly(driver).ChooseReportType(ActionType,node4);
} 
catch (Exception e) 
{
Test.log(Status.FAIL, "Fail to click semesterly Button " + e.getMessage());
Screenshot.TakeScreenshot(driver,"Semesterly button Fail to click");
throw e; 		
}   	
}
else 
{
 System.out.println("Invalid report type: " + reporttype);
 node4.fail("Invalid Report Type");
}	
}
catch (Exception e) 
{
Test.log(Status.FAIL, "Fail tO choose the Report Type : " + e.getMessage());
Screenshot.TakeScreenshot(driver," Failed to choose the report Type");
throw e; 		
}
}   
}



