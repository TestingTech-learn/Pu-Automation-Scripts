package d_Utilities;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtendReports {
	
	private static ExtentReports Extent;

	
	public static ExtentReports getinstane()
	{
		if(Extent == null) {
		 // Generate current timestamp in the desired format
        String timestamp = new SimpleDateFormat("yyyy-MM-dd-h-mm-ss-a").format(new Date());
        
        // Define the report directory and ensure it exists
        String reportPath = "D:\\Eclipse workspace\\pu_automationscripts\\src\\test\\resources\\Extent_Reports";
        new File(reportPath).mkdirs();
		
     // Construct the full path for the report file
        String FileName= reportPath + "\\ExtentSparkReport"+timestamp+ ".html"; 
     // Initialize the Spark reporter with the report path
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(FileName);
        sparkReporter.config().setReportName("Pu-Automation Report");
        sparkReporter.config().setDocumentTitle("PU_Test_ResultsS");
        sparkReporter.config().setTheme(Theme.STANDARD);
        
        // Initialize ExtentReports and attach the Spark reporter
         Extent = new ExtentReports();
        Extent.attachReporter(sparkReporter);
        Extent.setSystemInfo("Automation Tester", "Monalisa Ravi ");
	}
		
	return Extent;
	}
}
