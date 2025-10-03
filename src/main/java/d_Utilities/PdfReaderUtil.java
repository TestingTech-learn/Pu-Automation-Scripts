package d_Utilities;

import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

public class PdfReaderUtil
{
	
	public static String textwithspacing ="";
	public static String normalizedText = "";    

	
	 public static String extractTextFromPdf(String pdfUrl, int Pagenumber) throws MalformedURLException, IOException 
	 {
		 StringBuilder fullText = new StringBuilder();
		 
		 try (InputStream input = new URL(pdfUrl).openStream();
	                PDDocument pdfdocument = PDDocument.load(input)) 
		 {
	               PDFTextStripper stripper = new PDFTextStripper();
	               stripper.setLineSeparator("\n");
	               stripper.setStartPage(Pagenumber);
                   stripper.setEndPage(Pagenumber);
                   
                   textwithspacing = stripper.getText(pdfdocument);
                   normalizedText = textwithspacing.replaceAll("[ ]+", " ");               
                   
	 }
		  
	        return normalizedText;
		
	 }
}
