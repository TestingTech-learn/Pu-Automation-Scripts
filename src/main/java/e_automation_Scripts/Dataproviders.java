package e_automation_Scripts;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.DataProvider;

import d_Utilities.ConfigReader1;
import d_Utilities.ReadExcelFile;

public class Dataproviders {
	@DataProvider(name = "Tabulation Register")
	public Object[][] GetstudentTR() throws EncryptedDocumentException, IOException {

		return ReadExcelFile.Getexceldata(ConfigReader1.getProperty("Excelpath"));

	}

}
