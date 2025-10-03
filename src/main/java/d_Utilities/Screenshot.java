package d_Utilities;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;



public class Screenshot 

{
 
	
public static void TakeScreenshot(WebDriver driver,String filename)
{
String ScreenshotFolder = "D:\\Eclipse workspace\\pu_automationscripts\\src\\test\\resources\\ScreenshotFile";
		
File Directory = new File(ScreenshotFolder);

if(!Directory.exists())
{
Directory.mkdirs();
}
		
File ScreenshotFile=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		
String filepath =ScreenshotFolder + File.separator + filename + ".png";
		
File destination = new File (filepath);
		
try
{
Files.copy(ScreenshotFile.toPath(),destination.toPath());
System.out.println("screenshot saved at :"+filepath);
}

catch(IOException e)
{
System.err.println("failed to save screenshot: " + e.getMessage());
}
}	
}
