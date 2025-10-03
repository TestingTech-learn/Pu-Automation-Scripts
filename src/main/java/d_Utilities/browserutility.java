package d_Utilities;

import org.openqa.selenium.WebDriver;

public class browserutility 
{
 public WebDriver driver;
 
// Refresh the current page
public static void refresh(WebDriver driver)
{
driver.navigate().refresh();
System.out.println("Page refreshed");
}

// Navigate back to the previous page
 public static void back(WebDriver driver)
 {
driver.navigate().back();
System.out.println("Navigated back");	  
 }
 
 // Navigate forward to the next page (if available)
 public static void forward(WebDriver driver) 
 {
driver.navigate().forward();
 System.out.println("Navigated forward");
	   
 }
 
 // Maximize the browser window
 public static void maximize(WebDriver driver) 
 {
driver.manage().window().maximize();
System.out.println("Browser window maximized");
}
 
// Minimize the browser window (Optional)
 public static void minimize(WebDriver driver) 
 {
 driver.manage().window().minimize();
 System.out.println("Browser window minimized");
 }
 

// Close the current browser window
 public static void close(WebDriver driver)
{
 driver.close();
 System.out.println("Browser window closed");
 }
 
 // Quit the browser session completely
 public static void quit(WebDriver driver)
 {
  driver.quit();
 System.out.println("Browser session quit");
 }

}
