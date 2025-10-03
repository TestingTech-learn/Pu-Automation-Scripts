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

public class Semesterly 
{
public WebDriver driver;
public WebDriverWait wait;
public WebElement Section; 
public WebElement choosemonth;
public WebElement ChooseYear;
public WebElement ChooseBranch;
public WebElement ChooseSemester; 
public WebElement ChooseRegulation;
public WebElement ChooseExamType;
public WebElement Tabulationbutton;
public WebElement ResultButton;
public WebElement ProvisinalSheetButton;
public WebElement MarksheetButton;
	
	
public Semesterly(WebDriver driver)
{	
this.driver=driver;
wait = new WebDriverWait(driver, Duration.ofSeconds(50));	
}
	
public void SelectSection(String Group) 
{
Section=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("groupdrop")));
Section.click();
	   
Dropdowns.selectByVisibleText(Section, Group);
System.out.println("Exam Group selected");
}

public void SelectMonth(String Exammonth) 
{
choosemonth=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("exammonth")));
choosemonth.click();
		
Dropdowns.selectByVisibleText(choosemonth, Exammonth);
System.out.println("Exam Month selected");

}

public void SelectYear(String ExamYear)
{
ChooseYear=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("examyear")));
ChooseYear.click();	

Dropdowns.selectByVisibleText(ChooseYear,ExamYear );	
System.out.println("Exam Year selected");
}
	
public void SelectBranch(String BranchName)
{
		
ChooseBranch=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("branchdrop")));
ChooseBranch.click();

Dropdowns.selectByVisibleText(ChooseBranch, BranchName);	
System.out.println("BranchName selected");
}

public void SelectSemester(String semester)
{
		
ChooseSemester=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("semesterdrop")));
ChooseSemester.click();	

Dropdowns.selectByVisibleText(ChooseSemester, semester);	
System.out.println("Semseter selected");
		
}
	
	
public void SelectRegulation(String Regulation)
{ 
ChooseRegulation=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("regudrop")));
ChooseRegulation.click();

Dropdowns.selectByVisibleText(ChooseRegulation, Regulation);	
System.out.println("Regulation selected");
}

public void SelectExamType(String examtype)
{
		
ChooseExamType=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("examtypedrop")));
ChooseExamType.click();

Dropdowns.selectByVisibleText(ChooseExamType, examtype);	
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
		
ProvisinalSheetButton=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("btnPro")));
ProvisinalSheetButton.click();
System.out.println("provisionalsheet button clicked");
		 
}

public void clickMarkshet()
{
		
MarksheetButton=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("btnExc")));
MarksheetButton.click();
System.out.println("Marksheetsheet button clicked");
		
}

public void SemesterlyRunFlow(String Group, String Exammonth,String ExamYear,String BranchName,String semester,String Regulation,String examtype,ExtentTest Test)
{
try
{
ExtentTest node5 = Test.createNode("Report-Type Selection**Semesterly**");	
SelectSection(Group);
node5.pass("Exam Group Selected Successful");
SelectMonth(Exammonth);
node5.pass("exam month Selected Successful");
SelectYear(ExamYear);
node5.pass("exam year Selected Successful");
SelectBranch(BranchName);
node5.pass("Branch Name Selected Successful");
SelectRegulation(Regulation);
node5.pass("Regulation Selected Successful");
SelectSemester(semester);	
node5.pass("Semseter Selected Successful");
SelectExamType(examtype);
node5.pass("Exam Type  Selected Successful");	
}
catch (Exception e) 
{
Test.log(Status.FAIL, "Fail to Read The Excel Data: " + e.getMessage());
Screenshot.TakeScreenshot(driver," Failed to pass the data_driven objects ");
throw e; 
}	
}

public void ChooseReportType(String ActionType,ExtentTest node5 )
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

case"marksheet":
clickMarkshet();
node5.pass("Marksheetsheet button clicked");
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
