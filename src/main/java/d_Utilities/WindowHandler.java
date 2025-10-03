package d_Utilities;

import java.util.ArrayList;

import org.openqa.selenium.WebDriver;

public class WindowHandler 
{
	public  WebDriver driver;
	//switch to child window
	public static void switchtoChildWindow(WebDriver driver)
	{
		ArrayList<String>  ParentWindow = new ArrayList<>( driver.getWindowHandles());
		
		driver.switchTo().window(ParentWindow.get(1));
	}
	//switch to parent windows
	
	public static void switchtoParentWindow(WebDriver driver)
	{
		ArrayList<String>  ParentWindow = new ArrayList<>( driver.getWindowHandles());
		driver.switchTo().window(ParentWindow.get(0));
	}
	//close current window and switch back
	public static void CloseCurrentwinndowandSwitchBack(WebDriver driver)
	{
		ArrayList<String>  ParentWindow = new ArrayList<>( driver.getWindowHandles());
	 System.out.println(driver.getWindowHandles());
		
		
		driver.close();
		driver.switchTo().window(ParentWindow.get(0));
		
	}



}
