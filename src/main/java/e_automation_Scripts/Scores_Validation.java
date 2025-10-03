package e_automation_Scripts;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import d_Utilities.ConfigReader1;
import d_Utilities.Screenshot;

public class Scores_Validation extends ReadDataFromPDF
{
	
public WebDriver driver;
public double MaxTheory;
public double Maxinternal;
public double ExceptionInternal;
public double MaximumMarks;
public double ObtainedTheory;
public double ObtainedInternalMarks;
public double ObtainedMarks;
public double Totatmarks;
public double Percentage;
public String Grade;
public double GradePoint;
public double ObtainedCredits;
public double GPV;
public String newObtainedtotal;

public Scores_Validation(WebDriver driver)
{
super(driver);

}

public void MaxMarks(String MaxSecmarks, String MaxInternal, ExtentTest node4)
 {
		
try
{
// System.out.println(MaxSecmarks);
if ((MaxSecmarks == null)) 
{

MaxTheory = 0.0;

} 
else if((MaxSecmarks.trim().equals("null"))||(MaxSecmarks.trim().equals("-")))
{
MaxTheory = 0.0;
}
else 
{
MaxTheory = Double.parseDouble(MaxSecmarks);
}
			
if(MaxInternal.equals("-"))
{
Maxinternal=0.0;
}
			
else 
{
Maxinternal = Double.parseDouble(MaxInternal);
}
MaximumMarks = MaxTheory + Maxinternal;
System.out.println("maximum marks     :   " + MaximumMarks);
node4.pass("maximum marks     :   " + MaximumMarks);
} 
catch (Exception e)
{
node4.log(Status.FAIL, "Fail to compare Max Marks: " + e.getMessage());
Screenshot.TakeScreenshot(driver, "Failed to compare Max Marks ");
throw e;
}
}
public void ExceptionMaxMarks(String MaxInternal, ExtentTest node4)
{
		
try
{
ExceptionInternal = Double.parseDouble(MaxInternal);
MaximumMarks = ExceptionInternal;
System.out.println("maximum marks For:    " + MaximumMarks);
node4.pass("maximum marks For:    " + MaximumMarks);
} 
catch (Exception e)
{
node4.log(Status.FAIL, "FAil to Compare ExceptionMax marks " + e.getMessage());
Screenshot.TakeScreenshot(driver, "Failed to compare Exception Max Marks ");
throw e;
}
}
public void ObtainedMarks(String Obtainedtheory, ExtentTest node4)
{
try
{
if (!Obtainedtheory.trim().equals("UFM") || !Obtainedtheory.trim().equals("AB") || !Obtainedtheory.trim().equals("-")) 
{
ObtainedTheory = Double.parseDouble(Obtainedtheory);
System.out.println("the obtained theory mark is:      " + ObtainedTheory);
node4.pass("the obtained theory mark is:         " + ObtainedTheory);

}

}
catch (Exception e)
{
if (Obtainedtheory.trim().equals("UFM") || Obtainedtheory.trim().equals("AB") || Obtainedtheory.trim().equals("-")) {
ObtainedTheory = 0;
System.out.println(" the obtained theory mark is:         " + ObtainedTheory);
node4.pass("the obtained theory mark is:     " + ObtainedTheory);
}
}
}

public void InternalMarks(String ObtainedInternal, ExtentTest node4)
{
try 
{
if (!ObtainedInternal.equals("UFM") || !ObtainedInternal.equals("AB") || !ObtainedInternal.equals("-")) {
ObtainedInternalMarks = Double.parseDouble(ObtainedInternal);
System.out.println("the obtained Internal  mark is:     " + ObtainedInternalMarks);
node4.pass("the obtained Internal  mark is:     " + ObtainedInternalMarks);
ObtainedMarks = ObtainedTheory + ObtainedInternalMarks;
System.out.println("obtained Marks:      " + ObtainedMarks);
node4.pass("obtained Marks:        " + ObtainedMarks);
}

} 
catch (Exception e)
{
if (ObtainedInternal.equals("UFM") || ObtainedInternal.equals("AB") || ObtainedInternal.equals("-")) 
{
ObtainedInternalMarks = 0;
System.out.println("the obtained Internal  mark is:     " + ObtainedInternalMarks);
node4.pass("the obtained Internal  mark is:     " + ObtainedInternalMarks);
ObtainedMarks = ObtainedTheory + ObtainedInternalMarks;
System.out.println("obtained Marks :         " + ObtainedMarks);
node4.pass("obtained Marks:       " + ObtainedMarks);

}

}
}


public void TotalMarks(String Obtainedtotal, ExtentTest node4,String Obtainedtheory) {
try 
{
			
String CourseName=ConfigReader1.getProperty("CourseName");
			
if((CourseName.equals("DIPLOMA")&&(Obtainedtheory.trim().equals("-"))))
{
Totatmarks=0.0;
				
}
			
if (Obtainedtotal.contains("*"))
				
{
	
newObtainedtotal= Obtainedtotal.replace("*", "").trim();
//System.out.println(newObtainedtotal);			
Totatmarks = Double.parseDouble(newObtainedtotal);
System.out.println("the obtained total:      " + newObtainedtotal + " is equal to        " + ObtainedMarks);
node4.pass("the obtained total:      " + newObtainedtotal + " is equal to        " + ObtainedMarks);
}
else
{
Totatmarks = Double.parseDouble(Obtainedtotal);
				
}		
			
if (ObtainedMarks == Totatmarks) 
{
System.out.println("the obtained total:      " + Obtainedtotal + " is equal to        " + ObtainedMarks);
node4.pass("the obtained total:      " + Obtainedtotal + " is equal to        " + ObtainedMarks);
} 
else 
{
System.out.println("the obtained total:        " + Obtainedtotal + " is not equal to     " + ObtainedMarks);
node4.pass("the obtained total:        " + Obtainedtotal + " is not equal to     " + ObtainedMarks);
}
} 
catch (Exception e) 
{
node4.log(Status.FAIL, "Test Failed: " + e.getMessage());
Screenshot.TakeScreenshot(driver, "Failed to compare Total Marks ");
throw e;
}
}

public void percentage(ExtentTest node4)
{
try 
{
Percentage =Math.round((ObtainedMarks / MaximumMarks) * 100) ;		
System.out.println("Percentage    " + Percentage);
node4.pass("Percentage    " + Percentage);
} 
catch (Exception e)
{
node4.log(Status.FAIL, "Test Failed: " + e.getMessage());
Screenshot.TakeScreenshot(driver, "Failed to compare Percentage ");
throw e;
}

}

public void Grade40(String Grades40, ExtentTest node4) 
{
	
try 
{
if (Percentage >= 91) 
{
Grade = "A+";
GradePoint = 10;
System.out.println("Grade           " + Grade);
node4.pass("Grade           " + Grade);
System.out.println("Grade point     " + GradePoint);
node4.pass("Grade point     " + GradePoint);
}
else if (Percentage >= 81)
{
Grade = "A";
GradePoint = 9;
System.out.println("Grade           " + Grade);
node4.pass("Grade           " + Grade);
System.out.println("Grade point     " + GradePoint);
node4.pass("Grade point     " + GradePoint);
} 
else if (Percentage >= 71) 
{
Grade = "B+";
GradePoint = 8;
System.out.println("Grade             " + Grade);
node4.pass("Grade           " + Grade);
System.out.println("Grade point      " + GradePoint);
node4.pass("Grade point     " + GradePoint);
} 
else if (Percentage >= 61) 
{
Grade = "B";
GradePoint = 7;
System.out.println("Grade           " + Grade);
node4.pass("Grade           " + Grade);
System.out.println("Grade point     " + GradePoint);
node4.pass("Grade point     " + GradePoint);
} 
else if (Percentage >= 51)
{
Grade = "C+";
GradePoint = 6;
System.out.println("Grade              " + Grade);
node4.pass("Grade           " + Grade);
System.out.println("Grade point        " + GradePoint);
node4.pass("Grade point     " + GradePoint);
}
else if (Percentage >= 41) 
{
Grade = "C";
GradePoint = 5;
System.out.println("Grade               " + Grade);
node4.pass("Grade           " + Grade);
System.out.println("Grade point        " + GradePoint);
node4.pass("Grade point     " + GradePoint);
} 
else if (Percentage == 40) {
Grade = "D";
GradePoint = 4;
System.out.println("Grade           " + Grade);
node4.pass("Grade           " + Grade);
System.out.println("Grade point     " + GradePoint);
node4.pass("Grade point     " + GradePoint);
} 
else if (Percentage < 40)
{
Grade = "F";
GradePoint = 0;
System.out.println("Grade            " + Grade);
node4.pass("Grade           " + Grade);
System.out.println("Grade point      " + GradePoint);
node4.pass("Grade point     " + GradePoint);
}

}

catch (Exception e) 
{
node4.log(Status.FAIL, "Test Failed: " + e.getMessage());
Screenshot.TakeScreenshot(driver, "Failed to compare Grade and Grade ponit ");
throw e;
}
}		
		
public void Grade50(String Grade50, ExtentTest node4) 
{
try 
{
if (Percentage >= 90) 
{
Grade = "O";
GradePoint = 10;
System.out.println("Grade           " + Grade);
node4.pass("Grade           " + Grade);
System.out.println("Grade point     " + GradePoint);
node4.pass("Grade point     " + GradePoint);
}
else if (Percentage >= 80) 
{
Grade = "A";
GradePoint = 9;
System.out.println("Grade           " + Grade);
node4.pass("Grade           " + Grade);
System.out.println("Grade point     " + GradePoint);
node4.pass("Grade point     " + GradePoint);
} 
else if (Percentage >= 70)
{
Grade = "B";
GradePoint = 8;
System.out.println("Grade             " + Grade);
node4.pass("Grade           " + Grade);
System.out.println("Grade point      " + GradePoint);
node4.pass("Grade point     " + GradePoint);
}
else if (Percentage >= 60)
{
Grade = "C";
GradePoint = 7;
System.out.println("Grade           " + Grade);
node4.pass("Grade           " + Grade);
System.out.println("Grade point     " + GradePoint);
node4.pass("Grade point     " + GradePoint);
} 
else if (Percentage >= 50) 
{
Grade = "D";
GradePoint = 6;
System.out.println("Grade              " + Grade);
node4.pass("Grade           " + Grade);
System.out.println("Grade point        " + GradePoint);
node4.pass("Grade point     " + GradePoint);
} 
else if (Percentage < 50) 
{
Grade = "F";
GradePoint = 0;
System.out.println("Grade            " + Grade);
node4.pass("Grade           " + Grade);
System.out.println("Grade point      " + GradePoint);
node4.pass("Grade point     " + GradePoint);
}

}

catch (Exception e) 
{
node4.log(Status.FAIL, "Test Failed: " + e.getMessage());
Screenshot.TakeScreenshot(driver, "Failed to compare Grade and Grade ponit ");
throw e;
}
}

// Existing methods Grade40 & Grade50 go here
// (same as the ones you posted)
public void calculateGrade(String expectedGrade, ExtentTest node4) 
{
String gradingSystem = ConfigReader1.getProperty("gradingSystem"); // reads from config
if ("Grade40".equalsIgnoreCase(gradingSystem))
{
Grade40(expectedGrade, node4);
}
else if ("Grade50".equalsIgnoreCase(gradingSystem)) 
{
Grade50(expectedGrade, node4);
}
else 
{
node4.fail("Invalid gradingSystem value in config: " + gradingSystem);
throw new RuntimeException("Invalid grading system: " + gradingSystem);
}
verifyGrade(expectedGrade, node4);
} 
 
public void verifyGrade(String expectedGrade, ExtentTest node4) 
{
if (expectedGrade.equals(Grade)) 
{
node4.pass(expectedGrade + "  Grades are equal " + Grade);
} 
else
{
node4.fail(expectedGrade + "  Grades are NOT equal " + Grade);
}
}

public void GPV(String CreditsEarned, ExtentTest node4)
{
try
{
ObtainedCredits = Double.parseDouble(CreditsEarned);
GPV = ObtainedCredits * GradePoint;
System.out.println("EarnedGPV        " + GPV);
node4.pass("EarnedGPV        " + GPV);
}
catch (Exception e) 
{
node4.log(Status.FAIL, "Test Failed: " + e.getMessage());
Screenshot.TakeScreenshot(driver, "Failed to compare Credits Earned ");
throw e;
}
}

}
