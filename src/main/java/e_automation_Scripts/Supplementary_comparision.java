package e_automation_Scripts;

import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import d_Utilities.PdfReaderUtil;
import d_Utilities.Screenshot;
import d_Utilities.WindowHandler;

public class Supplementary_comparision 
{
public WebDriver driver;
public WebDriverWait wait;
public String pdfUrl;
public static String pageText;
public static String singleStudentText;

public static String StudentRegNo = " ";
public static String CourseName = " ";
public static String PaperCode = " ";
public static String PaperName = " ";
public static String TheoryorPractical = " ";
public static String MaxSecmarks = " ";
public static String MaxInternal = " ";
public static String MaxCredits = " ";
public static String Obtainedtheory = " ";
public static String ObtainedInternal = " ";
public static String Obtainedtotal = " ";
public static String Percentage = " ";
public static String Grade = " ";
public static String GradePoint = " ";
public static String CreditsEarned = " ";
public static String GPV = " ";
double GrandTotal = 0.0;
public static String SubjectTotal = " ";
public static String ObtainedMarks = "";
public static String MaximumMarks = "";
public static String Result=" ";

public Supplementary_comparision(WebDriver driver)
{
this.driver = driver;
wait = new WebDriverWait(driver, Duration.ofSeconds(20));

}

public void TabulationPDFReader(ExtentTest Test) throws InterruptedException, MalformedURLException, IOException 
{

ExtentTest node1 = Test.createNode("Read PDf From the URL");
// get the current page URL after window Switch
pdfUrl = driver.getCurrentUrl();
// System.out.println("PDF URL: " + pdfUrl);
node1.info("URL for the Current page " + pdfUrl);
Thread.sleep(8000);
}


public void BTech(ExtentTest Test, String storage) throws MalformedURLException, IOException

{
	
try (InputStream input = new URL(pdfUrl).openStream(); PDDocument pdfdocument = PDDocument.load(input)) 
{
ExtentTest node2 = Test.createNode("B.Tech ");
// print Total Number of Pages
System.out.println("------------------------------------");
int totalPages = pdfdocument.getNumberOfPages();
System.out.println("total pages in the PDF  " + totalPages);
node2.info("Total Number of pages " + totalPages);
System.out.println("------------------------------------");

// Loop for Each Subjects

for (int page = 1; page <= totalPages; page++) {
pageText = PdfReaderUtil.extractTextFromPdf(pdfUrl, page);
System.out.println(pageText);
System.out.println("Processing PageNo: " + page);
ExtentTest node5 = Test.createNode("Processing PageNo: " + page);
node5.info("Processing PageNo: " + page);

// regex pattern for Reg.No
Pattern patternR = Pattern.compile("[A-Z]{2}-\\d{9}[A-Z0-9]{1,3}");
Matcher matcherR = patternR.matcher(pageText);

// regex pattern for Grand Total
Pattern patternGPV = Pattern.compile("GPV\\s*:\\s*\\d+");
Matcher matcherGPV = patternGPV.matcher(pageText);

// regex pattern for Course name :
Pattern patternC = Pattern.compile("(?i)[A-Za-z.]+(?:\\s*\\([^)]+\\))?\\s+[IVXLC]+\\s+SEMESTER\\s+[A-Z]+-\\d{4}");
Matcher matcherC = patternC.matcher(pageText);

// regex pattern for Marks
String pattern1 =  
"\\b(CB\\w{2,3}-\\d{3,4})\\b"+
//"(CB\\w{2}-\\d{3,4})\\s+" + // Group 1: Course Code
 "([A-Za-z&+\\-/\\.\\s\u2013]+)"+
//"((?:[A-Za-z&+\\-/\\.\\s]+?))\\s+" + // Group 2: Course Name (non-greedy)
"(T|P)\\s*" + // Group 3: Type
"([\\d]+|-)?\\s+" + // Group 4: Max Marks
"([\\d]+|-)?\\s+" + // Group 5: Min Marks
"([\\d]+>>?|\\-+>>?|UFM>>?|AB>>?|\\d+|\\-+|UFM|AB)?\\s+" + // Group 6: Internal
"([\\d]+>>?|\\-+>>?|UFM>>?|AB>>?|\\d+|\\-+|UFM|AB)?\\s+" + // Group 7: External
"([\\d]+>>?|\\-+>>?|UFM>>?|AB>>?|\\d+|\\-+|UFM|AB)?\\s+" + // Group 8: Total
"([\\d]+>>?|\\-+>>?|UFM>>?|AB>>?|\\d+|\\-+|UFM|AB)?\\s+" + // Group 9: Final Total / Repeat
"([\\d]+>>?|\\-+>>?|UFM>>?|AB>>?|\\d+|\\-+|UFM|AB)?\\s+" + // Group 10: Credit
"([A-Z][\\+]?>>?|UFM>>?|AB>>?|F>>?|[A-Z][\\+]?|UFM|AB|F)?\\s*" + // Group 11: Grade
"([\\d]+>>?|\\-+>>?|UFM>>?|AB>>?|\\d+|\\-+|UFM|AB)?\\s*" + // Group 12: Grade Points
"([\\d]+>>?|\\-+>>?|UFM>>?|AB>>?|\\d+|\\-+|UFM|AB)?\\s*" + // Group 13: SGPA
"(\\d+>>?|\\d+)?";

Pattern PatternTP = Pattern.compile(pattern1, Pattern.DOTALL);
Matcher matcherTP = PatternTP.matcher(pageText);

if (matcherC.find())
{
	
CourseName = matcherC.group();
System.out.println("CourseName:" + CourseName);
node2.info("course name is  " + CourseName);
				
}
				
try 
{

ArrayList<String> GPVList = new ArrayList<>();

while (matcherR.find())
{

							
StudentRegNo = matcherR.group();
System.out.println("EnrollMentNo: " + StudentRegNo);

if (matcherGPV.find())
{
String GPVss = matcherGPV.group();
String[] parts = GPVss.split(" (?=\\d)");

// System.out.println("Text: " + parts[0].trim()); // "GPV: "
// System.out.println("Number: " + parts[1].trim()); // "121"

GrandTotal = Double.parseDouble(parts[1].trim());

System.out.println("GrandTotal    " + GrandTotal);
						
}

ExtentTest node3 = Test.createNode(StudentRegNo + "the following subjects and marks are shown below ");

while (matcherTP.find()) 
{
System.out.println("\n====== Theory & practical Subjects ======");
PaperCode = matcherTP.group(1);
PaperName = matcherTP.group(2);
TheoryorPractical = matcherTP.group(3);
MaxSecmarks = matcherTP.group(4);
MaxInternal = matcherTP.group(5);
MaxCredits = matcherTP.group(6);
Obtainedtheory = matcherTP.group(7);
ObtainedInternal = matcherTP.group(8);
Obtainedtotal = matcherTP.group(9);
Percentage = matcherTP.group(10);
Grade = matcherTP.group(11);
GradePoint = matcherTP.group(12);
CreditsEarned = matcherTP.group(13);
GPV = matcherTP.group(14);

System.out.println("Paper Code    : " + PaperCode);
System.out.println("Paper Name    : " + PaperName);
System.out.println("T/P           : " + TheoryorPractical);
System.out.println("Max-SE        : " + MaxSecmarks);
System.out.println("Max-IA        : " + MaxInternal);
System.out.println("MaxCredit     : " + MaxCredits);
System.out.println("OBT-SE        : " + Obtainedtheory);
System.out.println("OBT-IA        : " + ObtainedInternal);
System.out.println("OBT-TotalMarks: " + Obtainedtotal);
System.out.println("Percentage    : " + Percentage);
System.out.println("Grade         : " + Grade);
System.out.println("Grade Point   : " + GradePoint);
System.out.println("Credits Earned: " + CreditsEarned);
System.out.println("GPV           : " + GPV);
GPVList.add(GPV);
System.out.println("====================================");

String newPaperCode = PaperCode + TheoryorPractical;

d_Utilities.StudentdetailStorage.pdfValidation(StudentRegNo, newPaperCode, MaxSecmarks,
MaxInternal, MaxCredits, Obtainedtheory, ObtainedInternal, Obtainedtotal,
Percentage, Grade, GradePoint, CreditsEarned, GPV, storage, Test);

node3.pass("paper Code :   " + PaperCode);
node3.pass("Paper Name:   " + PaperName);
node3.pass("T/P          :" + TheoryorPractical);
node3.pass("TheoryMarks:  " + Obtainedtheory);
node3.pass("internal:     " + ObtainedInternal);
node3.pass("TotalMarks:   " + Obtainedtotal);
node3.pass("Percentage    : " + Percentage);
node3.pass("Grade         " + Grade);
node3.pass("Grade Point   : " + GradePoint);
node3.pass("Credits Earned: " + CreditsEarned);
node3.pass("GPV           : " + GPV);							

System.out.println("====================================");

if (matcherTP.group(1).equals("CBTE-111") || matcherTP.group(1).equals("CBTE-212")
|| matcherTP.group(1).equals("CBTE-312") || matcherTP.group(1).equals("CBTE-511")||matcherTP.group(1).equals("CBTE-412")||matcherTP.group(1).equals("CBTE-610")||matcherTP.group(1).equals("CBTE-712"))
{
break;
}
}

Pattern patternGPV1 = Pattern.compile("^GPV:\\\\s*\\\\d+$");
Matcher matcherGPV1 = patternGPV1.matcher(pageText);
if(matcherGPV1.find())
{
	Result=matcherGPV1.group();
	System.out.println(Result);
	
}

System.out.println("List of GPV Earned:   " + GPVList);
ExtentTest node41 = Test.createNode("list of earned GPV & Grand Total");
node3.pass("List of GPV Earned:   " + GPVList);
node41.pass("List of GPV Earned:   " + GPVList);

double Total = 0.0;
for (int i = 0; i < GPVList.size(); i++) 
{

if (GPVList.get(i).contains(">>"))
{								
SubjectTotal = GPVList.get(i).replaceAll(">>", " ").trim();
System.out.println(GPVList.get(i).replaceAll(">>", " ").trim());
Total += Double.parseDouble(SubjectTotal);
}
else if (!GPVList.get(i).contains(">>"))
{
Total += Double.parseDouble(GPVList.get(i));
}

}

System.out.println("Grand Total1:   " + Total);
node3.pass("Grand Total1:   " + Total);
node41.pass("Grand Total1:   " + Total);
if (GrandTotal == Total)
{
node41.pass("Both Student Register Number " + StudentRegNo + "on page number:  " + page+ " grand total " + GrandTotal + " is equals with List Total: " + Total);
System.out.println(GrandTotal + " is equal to " + Total);
}
else 
{
node41.fail("Both Student Register Number " + StudentRegNo + "on page number:  " + page+ " grand total " + GrandTotal + " is  Not equals with List Total: " + Total);
System.out.println(GrandTotal + " is not equal to " + Total);
}

GPVList.clear();
System.out.println("##############################################");
}
ExtentTest node42 = Test.createNode("##################################################################################");
// CompareStudentSubjectWise(Test,PaperName);
// close the current window and switch to parent window
}
catch (Exception e) 
{
ExtentTest node3 = Test	.createNode(StudentRegNo + "the following subjects and marks are shown below ");
Test.log(Status.FAIL, "Test Failed: " + e.getMessage());
node3.fail("Theoery and Practical suject " + "     " + "paper code-  " + PaperCode + "     "+ "with paper name-  " + PaperName);
node3.fail("Exception subject " + "     " + "paper code- " + PaperCode + "     "+ "with paper name-  " + PaperName + "     " + "T/P" + TheoryorPractical);
node3.fail("OBT-SE " + Obtainedtheory + "     " + "OBT-IA " + ObtainedInternal + "     "+ "OBT-TotalMarks" + Obtainedtotal);
node3.fail("Grade" + Grade);
Screenshot.TakeScreenshot(driver, "Extraction failed ");
throw e;
}
}
WindowHandler.CloseCurrentwinndowandSwitchBack(driver);
}
}

public void CourseType(String CourseName,ExtentTest Test,String storage) throws MalformedURLException, InterruptedException, IOException
{
Supplementary_comparision pdf = new Supplementary_comparision(driver);

if(CourseName.equalsIgnoreCase("B.TECH")) 
{
pdf.TabulationPDFReader(Test);
pdf.BTech( Test,storage);
			
}
else
{
System.out.println("No course Found");
}
}

public void CompareStudentSubjectWise(ExtentTest Test, String PaperName) 
{

// Pattern subjectPattern = Pattern.compile( "(CB\\w{2}-\\d{3,4})\\s+" );
ExtentTest node6 = Test.createNode("Subject Count comparision for two students");
Pattern subjectPattern = Pattern.compile("\\b(CB\\w{2,3}-\\d{3,4})\\b"+ "([A-Za-z&+\\-/\\.\\s\u2013]+)");
Pattern RegisterNoPatter = Pattern.compile("[A-Z]{2}-\\d{9}[A-Z0-9]{1,3}");

List<Integer> subjectCounts = new ArrayList<>();
int subjectCount = 0;

String[] lines = pageText.split("Regular\\s+\\d+|((T|P)\\s+\\d+)"); // split by new line

for (String line : lines)
{

//	System.out.println("ABC "  + line +" line");

if (RegisterNoPatter.matcher(line).find()) 
{
// New student foundjkhdf
// System.out.println("dshkjd");
if (subjectCount > 0) 
{
// System.out.println("nmdfsbmndsf"+subjectCounts);
subjectCounts.add(subjectCount); // store previous student's count
}
subjectCount = 0; // reset for new student
} 
else if (subjectPattern.matcher(line).find())
{
// System.out.println("subjectPatternmatcher.group();"+subjectPatternmatcher.group());
subjectCount++; // count subject line
// System.out.println("nmdfsbmndsf"+subjectCounts);
}

}

// Add last student's count
if (subjectCount > 0)
{
subjectCounts.add(subjectCount);
// System.out.println("nmdfsbmdfsgndsf"+subjectCounts);
}

// Print result
for (int i = 0; i < subjectCounts.size(); i++)
{
System.out.println("Student " + (i + 1) + " has " + subjectCounts.get(i) + " subjects.");
node6.pass("Student " + (i + 1) + " has " + subjectCounts.get(i) + " subjects.");
}
if (subjectCounts.size() >= 2)
{
int student1Subjects = subjectCounts.get(0);
int student2Subjects = subjectCounts.get(1);

if (student1Subjects == student2Subjects) 
{
System.out.println("✅ Both students have the same number of subjects: " + student1Subjects);
node6.pass("✅ Both students have the same number of subjects: " + student1Subjects);
}
else 
{
	
System.out.println("❌ Subject count differs:");
System.out.println("Student 1: " + student1Subjects + " subjects");
node6.fail("❌ Subject count differs:");
System.out.println("Student 2: " + student2Subjects + " subjects");
}
} 
else 
{
System.out.println("❗ Less than 2 students found in the input.");
node6.skip("❗ Less than 2 students found in the input.");
}

	}

}
