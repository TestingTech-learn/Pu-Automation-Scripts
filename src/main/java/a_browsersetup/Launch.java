package a_browsersetup;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Launch 
{
	
	
//Element initialization
public   WebDriver driver;

//choose Browser
public  WebDriver getdriver (String Browsername) 
{
	
if (Browsername.equalsIgnoreCase( "chromeB"))
{
	
driver=new ChromeDriver();
}

else if(Browsername.equalsIgnoreCase( "edge")) 
{
driver=new EdgeDriver();
}

else if(Browsername.equalsIgnoreCase( "firefox"))
{
driver= new FirefoxDriver();
}

else 
{
throw new IllegalArgumentException("Browser not supported: " + Browsername);
}

//Maximize the window after initializing the driver
driver.manage().window().maximize();

//Implicit Wait 
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

return driver;

}
}
