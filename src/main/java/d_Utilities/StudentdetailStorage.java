package d_Utilities;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.model.Test;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class StudentdetailStorage {

	public static Map<String, List<SubjectData>> NewstudentMap = new HashMap<>();
	public static Map<String, List<SubjectData>> oldstudentMap = new HashMap<>();

	// Inner class to store subject and mark
	public static class SubjectData {
		private String subject;
		private String MaxTheory;
		private String Maxinternal;
		private String Credits;
		private String obtainedtheory;
		private String obtainedpractical;
		private String obtainedTotal;
		private String percentage;
		private String Grade;
		private String Gradepoints;
		private String CreditsEarned;
		private String GPV;

		public SubjectData(String subject, String MaxTheory, String Maxinternal, String Credits, String obtainedtheory,
				String obtainedpractical, String obtainedTotal, String percentage, String Grade, String Gradepoints,
				String CreditsEarned, String GPV) {
			this.subject = subject;
			this.MaxTheory = MaxTheory;
			this.Maxinternal = Maxinternal;
			this.Credits = Credits;
			this.obtainedtheory = obtainedtheory;
			this.obtainedpractical = obtainedpractical;
			this.obtainedTotal = obtainedTotal;
			this.percentage = percentage;
			this.Grade = Grade;
			this.Gradepoints = Gradepoints;
			this.CreditsEarned = CreditsEarned;
			this.GPV = GPV;

		}

		public String getSubject() {
			return subject;
		}

		public String getMaxTheory() {
			return MaxTheory;
		}

		public String getMaxinternal() {
			return Maxinternal;
		}

		public String getCredits() {
			return Credits;
		}

		public String getobtainedtheory() {
			return obtainedtheory;
		}

		public String getobtainedpractical() {
			return obtainedpractical;
		}

		public String getobtainedTotal() {
			return obtainedTotal;
		}

		public String getpercentage() {
			return percentage;
		}

		public String getGarde() {
			return Grade;
		}

		public String getGradepoints() {
			return Gradepoints;
		}

		public String getCreditsEarned() {
			return CreditsEarned;
		}

		public String getGPV() {
			return GPV;
		}

		@Override
		public String toString() {
			return "{" + subject + ": " + MaxTheory + ": " + Maxinternal + ": " + Credits + ": " + obtainedtheory + ": "
					+ obtainedpractical + ": " + obtainedTotal + ": " + percentage + ": " + Grade + ": " + Gradepoints
					+ ": " + CreditsEarned + ": " + GPV + "}";
		}
	}

	// Structure: { regNum -> List of SubjectData }

	public static void pdfValidation(String reg_Num, String subject, String MaxTheory, String Maxinternal,
			String Credits, String obtainedtheory, String obtainedpractical, String obtainedTotal, String percentage,
			String Grade, String Gradepoints, String CreditsEarned, String GPV, String storage, ExtentTest Test) {
		ExtentTest node1 = Test.createNode(subject + " & " + "  Validation Scores" );
		//System.out.println("regNum: " + reg_Num);
		node1.info("regNum: " + reg_Num);
		//System.out.println("Subject: " + subject);
		node1.info("Subject: " + subject);
		//System.out.println("MaxTheory: " + MaxTheory);
		node1.info("MaxTheory: " + MaxTheory);
		//System.out.println("Maxinternal :    " + Maxinternal);
		node1.info("Maxinternal :    " + Maxinternal);
		//System.out.println("Credits :    " + Credits);
		node1.info("Credits :    " + Credits);
		//System.out.println("obtainedtheory : " + obtainedtheory);
		node1.info("obtainedtheory : " + obtainedtheory);
		//System.out.println("obtainedpractical : " + obtainedpractical);
		node1.info("obtainedpractical : " + obtainedpractical);
		//System.out.println("obtainedTotal  :" + obtainedTotal);
		node1.info("obtainedTotal  :" + obtainedTotal);
		//System.out.println("percentage :" + percentage);
		node1.info("percentage :" + percentage);
		//System.out.println("Garde :" + Garde);
		node1.info("Garde :" + Grade);
		//System.out.println("Gradepoints : " + Gradepoints);
		node1.info("Gradepoints : " + Gradepoints);
		//System.out.println("CreditsEarned :" + CreditsEarned);
		node1.info("CreditsEarned :" + CreditsEarned);
		//System.out.println("GPV  :" + GPV);
		node1.info("GPV  :" + GPV);

		if (storage.equals("old")) {
			// Create a new SubjectData object
			SubjectData olddata = new SubjectData(subject, MaxTheory, Maxinternal, Credits, obtainedtheory,
					obtainedpractical, obtainedTotal, percentage, Grade, Gradepoints, CreditsEarned, GPV);

			// Get the existing list for the student or create a new one
			List<SubjectData> oldsubjectList = oldstudentMap.getOrDefault(reg_Num, new ArrayList<>());

			// Add the new subject-mark pair
			oldsubjectList.add(olddata);

			// Update the map
			oldstudentMap.put(reg_Num, oldsubjectList);

			// Debug output
			// System.out.println("old studentMap state: " + oldstudentMap);
		} else if (storage.equals("New")) {

			// Create a new SubjectData object
			SubjectData newdata = new SubjectData(subject, MaxTheory, Maxinternal, Credits, obtainedtheory,
					obtainedpractical, obtainedTotal, percentage, Grade, Gradepoints, CreditsEarned, GPV);

			// Get the existing list for the student or create a new one
			List<SubjectData> newsubjectList = NewstudentMap.getOrDefault(reg_Num, new ArrayList<>());

			// Add the new subject-mark pair
			newsubjectList.add(newdata);

			// Update the map
			NewstudentMap.put(reg_Num, newsubjectList);

			// Debug output
			// System.out.println("new studentMap state: " + NewstudentMap);
			ExtentTest node2 = Test.createNode("##################################################################################");

		}

		System.out.println("old studentMap state1: " + oldstudentMap);
		node1.info("old studentMap state1: " + oldstudentMap);
		System.out.println("new studentMap state1: " + NewstudentMap);
		node1.info("new studentMap state1: " + NewstudentMap);
	}

}
