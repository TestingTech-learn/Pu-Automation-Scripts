package e_automation_Scripts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import d_Utilities.Actionclass;
import d_Utilities.Screenshot;
import d_Utilities.WindowHandler;

public class DownloadTR_PDF 
{
public WebDriver driver;
public WebDriverWait wait;
public WebElement Download;
public WebElement ChoosePDF;

public DownloadTR_PDF(WebDriver driver) 
{
this.driver = driver;
wait = new WebDriverWait(driver, Duration.ofSeconds(20));

}

public void DownloadReportCard(ExtentTest Test ) throws InterruptedException {
try
{
// use Action class to download the PDF
Thread.sleep(5000);
ExtentTest node1 = Test.createNode("Download the Pdf Form of Tabulation Register");
Download = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='dx-menu-item-popout-container']")));
Actionclass.click(driver, Download);
node1.pass("downloaded button clicked");

ChoosePDF = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='PDF']")));
Actionclass.click(driver, ChoosePDF);
node1.pass("Choose Pdf and clicked");
node1.pass("TR downloded Successful");
Thread.sleep(20000);

// use window Switch to reader the pdf which is opened in new page
WindowHandler.switchtoChildWindow(driver);
node1.pass(" window Switch Sucessful");


//		String pdfUrl = driver.getCurrentUrl();
//		System.out.println("PDF URL: " + pdfUrl);
System.out.println("Report Card downloaded");
} 
catch (Exception e) 
{
Test.log(Status.FAIL, "Fail to Download the TR: " + e.getMessage());
Screenshot.TakeScreenshot(driver, "TR Dowload Failed");
throw e;
}

}

}
