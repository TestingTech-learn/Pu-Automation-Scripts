package b_launchsite;

import org.openqa.selenium.WebDriver;

import a_browsersetup.Launch;

public class pu_sitelaunch 
{
	
//Element initialization
public	WebDriver driver;

//here we call the browser and pass the URL;

public WebDriver Goto(String Browsername ,String Url) throws InterruptedException 

{
Launch browserlaunch = new Launch();
driver = browserlaunch.getdriver(Browsername);
driver.navigate().to(Url);		 
return driver;
 
}
	
}
