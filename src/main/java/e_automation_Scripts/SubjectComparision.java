package e_automation_Scripts;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import d_Utilities.StudentdetailStorage;
import d_Utilities.StudentdetailStorage.SubjectData;

public class SubjectComparision extends Supplementary_comparision  {

private final StudentdetailStorage test = new StudentdetailStorage();
public static String MaxTheory = " ";
public static String MaxInternal = " ";
public static String credits = " ";
public static String obtainedTheory = " ";
public static String ObtainedInternal = " ";
public static String ObtainedTotal = " ";
public static String percentage = " ";
public static String Grade = " ";
public static String Gradepoint = " ";
public static String CreditsEarned = " ";
public static String GPV = " ";

public SubjectComparision(WebDriver driver) 
{
super(driver);

}

public void compareResults(ExtentTest Test) 
{
		
ExtentTest node1 = Test.createNode("subject Comparision TR");
Map<String, List<SubjectData>> oldMap = test.oldstudentMap;
Map<String, List<SubjectData>> newMap = test.NewstudentMap;

System.out.println("Old records: " + oldMap.size());
node1.info("Old records: " + oldMap.size());
System.out.println("New records: " + newMap.size());
node1.info("New records: " + newMap.size());
// Identify registration number changes
Set<String> commonRegNos = new HashSet<>(oldMap.keySet());
commonRegNos.retainAll(newMap.keySet());

Set<String> removedRegNos = new HashSet<>(oldMap.keySet());
removedRegNos.removeAll(newMap.keySet());

Set<String> addedRegNos = new HashSet<>(newMap.keySet());
addedRegNos.removeAll(oldMap.keySet());


ExtentTest node2 = Test.createNode("==== REGISTRATION NUMBER ANALYSIS ====");
// 2. Print detailed registration number analysis
System.out.println("==== REGISTRATION NUMBER ANALYSIS ====");
// Common registrations
System.out.println("\n[COMMON REGISTRATIONS]");
ExtentTest node3 = node2.createNode("\n[COMMON REGISTRATIONS]");

System.out.println("Count: " + commonRegNos.size());
node3.info("Count: " + commonRegNos.size());
if (!commonRegNos.isEmpty()) 
{
System.out.println("Registrations: " + commonRegNos);
node3.pass("Registrations: " + commonRegNos);
}
else 
{
System.out.println("No common registrations found");
node3.fail("No common registrations found");
}

// Removed registrations
System.out.println("\n[REMOVED REGISTRATIONS]");
ExtentTest node4 = node2.createNode("\n[REMOVED REGISTRATIONS]");
System.out.println("Count: " + removedRegNos.size());
node4.info("Count: " + removedRegNos.size());
if (!removedRegNos.isEmpty()) 
{
System.out.println("Registrations: " + removedRegNos);
node4.pass("Registrations: " + removedRegNos);
}
else
{
System.out.println("No registrations removed");
node4.fail("No registrations removed");
}
// Added registrations
ExtentTest node5 = node2.createNode("\n[ADDED REGISTRATIONS]");
System.out.println("\n[ADDED REGISTRATIONS]");
System.out.println("Count: " + addedRegNos.size());
node5.info("Count: " + addedRegNos.size());
if (!addedRegNos.isEmpty()) 
{
System.out.println("Registrations: " + addedRegNos);
node5.warning("Registrations: " + addedRegNos);
}
else 
{
System.out.println("No new registrations added");
node5.info("No new registrations added");
}		
System.out.println("\n" + "=".repeat(50) + "\n");

// 3. Compare subjects for common registrations
ExtentTest node6 = Test.createNode("==== SUBJECT COMPARISON FOR COMMON REGISTRATIONS ====");
System.out.println("==== SUBJECT COMPARISON FOR COMMON REGISTRATIONS ====");
if (commonRegNos.isEmpty())
{
System.out.println("No common registrations to compare subjects");
node6.fail("No common registrations to compare subjects");
return;
}

for (String regNo : commonRegNos)
{
List<SubjectData> oldSubjects = oldMap.get(regNo);
List<SubjectData> newSubjects = newMap.get(regNo);

System.out.println("\nRegistration: " + regNo);
node6.info("\nRegistration: " + regNo);
System.out.println("Old Subjects: " + oldSubjects);
node6.info("Old Subjects: " + oldSubjects);
System.out.println("New Subjects: " + newSubjects);
node6.info("New Subjects: " + newSubjects);
System.out.println("\nSubject-wise Comparison:");

// Create a working copy of new subjects
List<SubjectData> newSubjectsCopy = new ArrayList<>(newSubjects);
boolean allSubjectsMatch = true;

// Compare each old subject
for (SubjectData oldSub : oldSubjects) 
{
boolean foundMatch = false;
Iterator<SubjectData> iterator = newSubjectsCopy.iterator();

while (iterator.hasNext()) 
{
					
SubjectData newSub = iterator.next();
					
// System.out.println(oldSub);
// System.out.println(newSub);
					
String OldSubData = oldSub.toString().replaceAll(">>", "").trim();
String NewsubData = newSub.toString().replaceAll(">>", "").trim();
// System.out.println(OldSubData);
// System.out.println(NewsubData);

if (OldSubData.equals(NewsubData)) 
{
ExtentTest node7 = node6.createNode("\nRegistration: " + regNo + "\nSubject-wise Comparison:");
// Exact match found
System.out.println("  MATCH: " + oldSub.getSubject());
node7.pass("  MATCH: " + oldSub.getSubject());
System.out.println("    Old: " + oldSub.toString());
node7.pass("  Old: " + oldSub.toString());
System.out.println("    New: " + newSub.toString());
node7.pass("   New: " + newSub.toString());
// System.out.println(" MATCH: " + oldSub.getSubject() + " - " +
// oldSub.toString());

iterator.remove();
foundMatch = true;
break;
}

}

if (!foundMatch) 
{
// Check if paper code exists but marks are different
	
boolean paperCodeExists = false;
for (SubjectData newSub : newSubjects) 
{
if (oldSub.getSubject().equals(newSub.getSubject()))
{
							
paperCodeExists = true;
ExtentTest node7 = node6.createNode("\nRegistration: " + regNo + "\nSubject-wise Comparison:");
System.out.println("  MISMATCH: " + oldSub.getSubject());
node7.skip("  MISMATCH: " + oldSub.getSubject());
System.out.println("    Old: " + oldSub.toString());
node7.info("  Old: " + oldSub.toString());
System.out.println("    New: " + newSub.toString());
node7.info("   New: " + newSub.toString());
int start = newSub.toString().indexOf('{') + 1;
int end = newSub.toString().indexOf('}');
String inner = newSub.toString().substring(start, end).trim();

// Split the inner string by colon and trim each part
String[] parts = inner.split(":");
for (int i = 0; i < parts.length; i++) 
{
parts[i] = parts[i].trim().toString().replaceAll(">>", "").trim();
// System.out.println("i"+i+"parts[i]"+parts[i]);
}
							
MaxTheory = parts[1];
MaxInternal = parts[2];
credits = parts[3];
obtainedTheory = parts[4];
ObtainedInternal = parts[5];
ObtainedTotal = parts[6];
percentage = parts[7];
Grade = parts[8];
Gradepoint = parts[9];
CreditsEarned = parts[10];
GPV = parts[11];

// Print each individual part
// for (String part : parts) 
//{
//System.out.println(part);
//}
System.out.println("*******Validation******");
Scores_Validation pdf = new Scores_Validation(driver);
ExtentTest node8 = node7.createNode("*******Validation******");
pdf.MaxMarks(MaxTheory, MaxInternal, node8);
pdf.ObtainedMarks(obtainedTheory, node8);
pdf.InternalMarks(ObtainedInternal, node8);
pdf.TotalMarks(ObtainedTotal, node8,Obtainedtheory);
pdf.percentage(node8);
pdf.calculateGrade(Grade, node8);
pdf.GPV(CreditsEarned, node8);
System.out.println("*******Validation Completed ******");
node8.info("*******Validation Completed ******");
break;

}

}

if (!paperCodeExists) 
{
						
ExtentTest node7 = node6.createNode("\nRegistration: " + regNo + "\nSubject-wise Comparison:");
System.out.println("  MISSING IN NEW: " + oldSub.getSubject() + " - " + oldSub.toString());
node7.info("  MISSING IN NEW: " + oldSub.getSubject() + " - " + oldSub.toString());
					
}

allSubjectsMatch = false;

}
			
}

// Check for new subjects not present in old
for (SubjectData newSub : newSubjectsCopy)
{
boolean paperCodeExists = false;
for (SubjectData oldSub : oldSubjects)
{
if (newSub.getSubject().equals(oldSub.getSubject()))
{
paperCodeExists = true;
break;
}
}

if (!paperCodeExists)
{
ExtentTest node7 = node6.createNode("\nRegistration: " + regNo + "\nSubject-wise Comparison:");
System.out.println("  NEW SUBJECT ADDED: " + newSub.getSubject() + " - " + newSub.toString());
node7.fail(("  NEW SUBJECT ADDED: " + newSub.getSubject() + " - " + newSub.toString()));
allSubjectsMatch = false;

}
			
}

if (allSubjectsMatch)
{
ExtentTest node7 = node6.createNode("\nRegistration: " + regNo + "\nSubject-wise Comparison:");
System.out.println("  ALL SUBJECTS MATCH EXACTLY");
node7.fail("  ALL SUBJECTS MATCH EXACTLY");
}
System.out.println("==============================");
ExtentTest node9 = node6.createNode("=======================================================");	
			
}
		
}
	
	 
}

