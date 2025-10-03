package d_Utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader1 
{
	
private static  Properties  property;
	 
public static void loadproperties() 
{ 
property = new Properties();
		
try 
{
			
FileInputStream fis = new FileInputStream("src/test/java/config.properties");
property.load(fis);
		
}
catch (IOException e)
{
e.printStackTrace();
throw new RuntimeException("Failed to load config.properties file");		
}
		
}
public static String getProperty(String key)
{	
			
if(property == null)
{
loadproperties();
				
}
			
//return base.BaseTest(key);
			
return property.getProperty(key);
		
}
		
}


