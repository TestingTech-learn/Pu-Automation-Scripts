package d_Utilities;

import java.util.ArrayList;
import java.util.Map;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Scrollintoview {
	
	
	
	public static  void scrolLView(WebDriver driver, WebElement element) 
	{
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView();", element);
        } catch (Exception e) {
            System.out.println("⚠️ Failed to scroll into view: " + e.getMessage());
        }

}
	
	

}