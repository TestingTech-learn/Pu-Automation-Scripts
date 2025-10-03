package e_automation_Scripts;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import d_Utilities.Dropdowns;
import d_Utilities.Screenshot;


public class Yearly 
{
public WebDriver driver;
public WebDriverWait wait;
public WebElement month;
public WebElement Year;
public WebElement College;
public WebElement Branch;
public WebElement Regulations;
public WebElement Semester;
public WebElement Examtype;
public WebElement Tabulationbutton;
public WebElement ResultButton;
public WebElement ProvisinalSheetButton;

	
public Yearly(WebDriver driver)
{
this.driver=driver;
wait = new WebDriverWait(driver, Duration.ofSeconds(50));		
}
	
public void selectMonth(String Exammonth)
{	
month= wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("exammonth")));
month.click();	
		
Dropdowns.selectByValue(month,Exammonth);
System.out.println("Exam Month selected");		
}

public void SelectYear(String ExamYear)
{
		
Year=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("examyear")));
Year.click();

//List<WebElement> summa1 = driver.findElements(By.xpath("//select[@id='examyear']/option"));	
Dropdowns.selectByVisibleText(Year,ExamYear);
System.out.println("Exam Year selected");	
		
}
	
public void SelectCollege(String Collegename)
{
		
College=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("groupdrop")));
College.click();
		
Dropdowns.selectByValue(College, Collegename);
System.out.println("College name selected");	
}
	
public void SelectBranch(String BranchName)
{
		
Branch=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("branchdrop")));
Branch.click();
Dropdowns.selectByValue(Branch, BranchName);
System.out.println("branch name selected");		
}
public void selectRegulation(String Regulation)
{
		
Regulations=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("regudrop")));
Regulations.click();
		
Dropdowns.selectByVisibleText(Regulations, Regulation);
System.out.println("Regulation selected");	
		
}
	
public void Selectsemster(String semester)
{
		
Semester=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("semesterdrop")));
Semester.click();
		
Dropdowns.selectByValue(Semester, semester);
System.out.println("Semseter selected");
			
}
	
public void SelectExamTYpe(String examType) 
{
		
Examtype=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("examtypedrop")));
Examtype.click();
		
Dropdowns.selectByVisibleText(Examtype, examType);
System.out.println("Exam Type selected");	
		
}

public void clcikTabulation()
{
		
Tabulationbutton=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("btnTR")));
Tabulationbutton.click();
		
System.out.println("Tabulation clicked");	 
		
}

public void ClickResult() 
{
		
ResultButton=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("btnRes")));
ResultButton.click();
System.out.println("Result clicked ");	
		
}

public void ClickProvisinalSheet()
{
		
ProvisinalSheetButton=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("btnPSheet")));
ProvisinalSheetButton.click();	
		
System.out.println("provisionalsheet button clicked");	
		
}
public void YearlyRunFlow(String Exammonth,String ExamYear,String Collegename,String BranchName ,String Regulation,String semester,String examType,ExtentTest Test)
{
try
{
ExtentTest node5 = Test.createNode("Report-Type Selection**Semesterly**");	
SelectCollege(Collegename);
node5.pass("colege name Selected Successful");
selectMonth(Exammonth);
node5.pass("exam month Selected Successful");
SelectYear(ExamYear);
node5.pass("exam year Selected Successful");
SelectBranch(BranchName);
node5.pass("Branch Name Selected Successful");
selectRegulation(Regulation);
node5.pass("Regulation Selected Successful");
Selectsemster(semester);
node5.pass("Semseter Selected Successful");
SelectExamTYpe(examType);	
node5.pass("Exam Type  Selected Successful");	
}
catch (Exception e) 
{
Test.log(Status.FAIL, "Test Failed: " + e.getMessage());
Screenshot.TakeScreenshot(driver," Failed to  pass the data_driven objects ");
throw e; 
}

}
		
public void ChooseReportType(String ActionType,ExtentTest node5)
{
		
try
{
switch(ActionType.toLowerCase())
{
case"tabulation":			
clcikTabulation();
node5.pass("Tabulation button clicked successful");	
break;

case"result":			
ClickResult() ;
node5.pass("Result button clicked Successful");
break;

case "provisionalsheet":
ClickProvisinalSheet();
node5.pass("provisionalsheet button clicked");
break;

default:
throw new IllegalArgumentException("Invalid action type: " + ActionType);
}
		
}
catch (Exception e) 
{
node5.log(Status.FAIL, "Test Failed: " + e.getMessage());
Screenshot.TakeScreenshot(driver," Failed to choose the Report Type");
throw e; 		
}
}
}
