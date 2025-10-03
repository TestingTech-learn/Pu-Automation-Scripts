package d_Utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class Actionclass {
	
	public WebDriver driver;
	
	//this action is for single click
	public static void click(WebDriver driver,WebElement Element)
	{
		new Actions(driver).moveToElement(Element).click().perform();
	}
	
	//this actions is for double click
	public static void doubleclick(WebDriver driver,WebElement Element)

	{
		new Actions(driver).moveToElement(Element).doubleClick().perform();
	}
	//this action is for right click
	
	public static void RightClick(WebDriver driver,WebElement Element)
	{
		new Actions(driver).moveToElement(Element).contextClick().perform();

	}
	//this action is for mousehover
	public static void hoever(WebDriver driver,WebElement Element)
	{
		new Actions(driver).moveToElement(Element).perform();
		
	}
	//this action is for drag and drop
	public static void DragandDrop(WebDriver driver, WebElement source, WebElement target)
	{
		new Actions(driver).dragAndDrop(source, target).perform();
	}
}

	