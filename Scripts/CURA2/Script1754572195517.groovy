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
import org.openqa.selenium.chrome.ChromeDriver as ChromeDriver
import org.openqa.selenium.chrome.ChromeOptions as ChromeOptions
import com.kms.katalon.core.webui.driver.DriverFactory as DriverFactory

// --- Buka Chrome dalam mode Incognito ---
ChromeOptions options = new ChromeOptions()

options.addArguments('--incognito')

// Ubah driver Katalon menjadi Chrome dengan mode incognito
DriverFactory.changeWebDriver(new ChromeDriver(options))

// --- Langkah test ---
WebUI.navigateToUrl('https://katalon-demo-cura.herokuapp.com/')

WebUI.maximizeWindow()

WebUI.click(findTestObject('Page_Home/btn_MakeAppointment'))

WebUI.sendKeys(findTestObject('Page_Login/input_Username'), 'John Doe')

WebUI.sendKeys(findTestObject('Page_Login/input_Password'), 'ThisIsNotAPassword')

WebUI.click(findTestObject('Page_Login/btn_Login'))

WebUI.click(findTestObject('Page_Appointment/select_Facility'))

WebUI.click(findTestObject('Page_Appointment/checkbox_Readmission'))

WebUI.click(findTestObject('Page_Appointment/radio_Medicaid'))

WebUI.setText(findTestObject('Page_Appointment/input_VisitDate'), '28/08/2025')

WebUI.setText(findTestObject('Page_Appointment/textarea_Comment'), 'test 123')

WebUI.click(findTestObject('Page_Appointment/btn_BookAppointment'))

WebUI.verifyTextPresent('Appointment Confirmation', false)

WebUI.verifyElementText(findTestObject('Page_Confirmation/text_ConfirmFacility'), 'Hongkong CURA Healthcare Center')

WebUI.closeBrowser()

