import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import com.itextpdf.text.Document
import com.itextpdf.text.Image
import com.itextpdf.text.Paragraph
import com.itextpdf.text.pdf.PdfWriter

public class PDFReportGenerator {

	static void createPDFReport(Map<String, String> steps, String reportPath, String title) {
		Document document = new Document()
		PdfWriter.getInstance(document, new FileOutputStream(reportPath))
		document.open()

		// Add title
		document.add(new Paragraph(title))
		document.add(new Paragraph(" "))

		// Add each step
		steps.each { stepDesc, path ->
			document.add(new Paragraph("Step: " + stepDesc))
			if (new File(path).exists()) {
				Image img = Image.getInstance(path)
				img.scaleToFit(500, 500)
				document.add(img)
			} else {
				document.add(new Paragraph("Screenshot not found: " + path))
			}
			document.add(new Paragraph(" "))
		}

		document.close()
	}
}
