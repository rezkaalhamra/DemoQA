import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import org.openqa.selenium.WebElement as WebElement
import com.kms.katalon.core.webui.common.WebUiCommonHelper as WebUiCommonHelper
import com.kms.katalon.core.webui.driver.DriverFactory as DriverFactory
import org.openqa.selenium.JavascriptExecutor as JavascriptExecutor
import com.itextpdf.text.Document
import com.itextpdf.text.pdf.PdfWriter

//int counter = 1
//String testid = TestID

String basePath = "D:\\DemoQA\\TestReports\\Screenshots\\" + TestID + "\\"
String pdfPath = "D:\\DemoQA\\TestReports\\DemoQA_TestReport - " + TestID + ".pdf"

// Deklarasi Map untuk menyimpan step dan screenshot
Map<String, String> steps = [:]

// Pastikan folder screenshot ada
File screenshotFolder = new File(basePath)
if (!screenshotFolder.exists()) {
	screenshotFolder.mkdirs()
}

// ================================
// Step 1: Open Browser & Navigate
// ================================
WebUI.openBrowser('')
WebUI.navigateToUrl('https://demoqa.com/automation-practice-form')
WebUI.maximizeWindow()
String step1 = basePath + "step1_home.png"
WebUI.takeScreenshot(step1)
steps.put("Open browser and navigate to form", step1)

// ================================
// Step 2: Fill FirstName & LastName
// ================================
WebUI.click(findTestObject('Object Repository/Page_DEMOQA/input_firstName'))
WebUI.sendKeys(findTestObject('Object Repository/Page_DEMOQA/input_firstName'), FirstName)
WebUI.sendKeys(findTestObject('Object Repository/Page_DEMOQA/input_lastName'), LastName)
String step2 = basePath + "step2_name.png"
WebUI.takeScreenshot(step2)
steps.put("Fill FirstName & LastName", step2)

// ================================
// Step 3: Fill Email & Gender
// ================================
WebUI.click(findTestObject('Object Repository/Page_DEMOQA/input_Email'))
WebUI.sendKeys(findTestObject('Object Repository/Page_DEMOQA/input_Email'), Email)
WebUI.click(findTestObject('Object Repository/Page_DEMOQA/Rad_Gender', [('Gender') : Gender]), FailureHandling.OPTIONAL)
String step3 = basePath + "step3_email_gender.png"
WebUI.takeScreenshot(step3)
steps.put("Fill Email & select Gender", step3)

// ================================
// Step 4: Fill Mobile Number
// ================================
WebUI.click(findTestObject('Page_DEMOQA/input_MobileNumber'))
WebUI.sendKeys(findTestObject('Page_DEMOQA/input_MobileNumber'), MobileNumber)
String step4 = basePath + "step4_mobile.png"
WebUI.takeScreenshot(step4)
steps.put("Fill Mobile Number", step4)

// ================================
// Step 5: Fill Date of Birth
// ================================
WebUI.click(findTestObject('Page_DEMOQA/input_DateOfBirth'))
WebUI.sendKeys(findTestObject('Page_DEMOQA/input_DateOfBirth'), Keys.chord(Keys.CONTROL, 'a'))
WebUI.sendKeys(findTestObject('Page_DEMOQA/input_DateOfBirth'), DOB)
String step5 = basePath + "step5_dob.png"
WebUI.takeScreenshot(step5)
steps.put("Fill Date of Birth", step5)

// ================================
// Step 6: Fill Subjects
// ================================
WebUI.click(findTestObject('Page_DEMOQA/input_Subjects'))
WebUI.sendKeys(findTestObject('Page_DEMOQA/input_Subjects'), Subjects)
WebUI.delay(1)
WebUI.sendKeys(findTestObject('Page_DEMOQA/input_Subjects'), Keys.chord(Keys.ENTER))
String step6 = basePath + "step6_subjects.png"
WebUI.takeScreenshot(step6)
steps.put("Fill Subjects", step6)

// ================================
// Step 7: Select Hobbies
// ================================
WebUI.scrollToElement(findTestObject('Page_DEMOQA/CB_hobbies', [('Hobbies') : Hobbies]), 3)
WebUI.click(findTestObject('Page_DEMOQA/CB_hobbies', [('Hobbies') : Hobbies]))
String step7 = basePath + "step7_hobbies.png"
WebUI.takeScreenshot(step7)
steps.put("Select Hobbies", step7)

// ================================
// Step 8: Upload Picture
// ================================
String filePath = 'D:\\DemoQA\\TechTest_DemoQA\\Data Files\\test.jpg'
WebUI.scrollToElement(findTestObject('Page_DEMOQA/input_UploadPicture'), 3)
WebUI.uploadFile(findTestObject('Page_DEMOQA/input_UploadPicture'), filePath)
String step8 = basePath + "step8_upload.png"
WebUI.takeScreenshot(step8)
steps.put("Upload Picture", step8)

// ================================
// Step 9: Fill Current Address
// ================================
WebUI.scrollToElement(findTestObject('Page_DEMOQA/textarea_currentAddress'), 3)
WebUI.setText(findTestObject('Page_DEMOQA/textarea_currentAddress'), CurrentAddress)
String step9 = basePath + "step9_address.png"
WebUI.takeScreenshot(step9)
steps.put("Fill Current Address", step9)

// ================================
// Step 10: Select State & City
// ================================
WebUI.scrollToElement(findTestObject('Page_DEMOQA/Dropdown_State'), 3)
WebUI.click(findTestObject('Page_DEMOQA/Dropdown_State'))
WebUI.sendKeys(findTestObject('Page_DEMOQA/Input_State'), State)
WebUI.sendKeys(findTestObject('Page_DEMOQA/Input_State'), Keys.chord(Keys.ENTER))

WebUI.scrollToElement(findTestObject('Page_DEMOQA/Dropdown_City'), 3)
WebUI.click(findTestObject('Page_DEMOQA/Dropdown_City'))
WebUI.sendKeys(findTestObject('Page_DEMOQA/Input_City'), City)
WebUI.sendKeys(findTestObject('Page_DEMOQA/Input_City'), Keys.chord(Keys.ENTER))

String step10 = basePath + "step10_state_city.png"
WebUI.takeScreenshot(step10)
steps.put("Select State & City", step10)

// ================================
// Step 11: Submit Form
// ================================
WebUI.scrollToElement(findTestObject('Page_DEMOQA/Btn_Submit'), 3)
WebUI.click(findTestObject('Page_DEMOQA/Btn_Submit'))
String step11 = basePath + "step11_submit.png"
WebUI.takeScreenshot(step11)
steps.put("Submit Form", step11)

// ================================
// Step 12: Assertion
// ================================
WebUI.verifyElementPresent(findTestObject('Page_DEMOQA/TXT_Thanks'), 5, FailureHandling.OPTIONAL)
String step12 = basePath + "step12_assertion.png"
WebUI.takeScreenshot(step12)
steps.put("Verify Thank You Message", step12)

// ================================
// Step 13: Generate PDF Report
// ================================
PDFReportGenerator.createPDFReport(steps, pdfPath, "DemoQA Automation Test Report - " + TestID)

// ================================
// Step 14: Close Browser
// ================================
WebUI.closeBrowser()

