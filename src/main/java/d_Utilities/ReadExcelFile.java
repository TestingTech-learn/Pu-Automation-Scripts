package d_Utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadExcelFile {

	public static Workbook wb;
	public static Sheet sheet;

	public static Object[][] Getexceldata(String excelPath) throws EncryptedDocumentException, IOException {

		try {
			FileInputStream fis = new FileInputStream(excelPath);
			wb = WorkbookFactory.create(fis);
			sheet = wb.getSheet("SHEET1");
			int rowCount = sheet.getPhysicalNumberOfRows();
			int colCount = sheet.getRow(0).getLastCellNum();
			Object[][] data = new Object[rowCount - 1][colCount];

			for (int i = 1; i < rowCount; i++) {
				Row row = sheet.getRow(i);

				for (int j = 0; j < colCount; j++) {
					Cell cell = row.getCell(j);
					data[i - 1][j] = cell != null ? cell.toString().trim() : "";
				}
			}
			return data;
		} catch (FileNotFoundException e) {
			System.out.println("GFGFDGDF");
			e.printStackTrace();
			return new Object[0][0];
		}

	}
}
