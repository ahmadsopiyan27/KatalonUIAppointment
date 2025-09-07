import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.openBrowser('')

WebUI.navigateToUrl('https://katalon-demo-cura.herokuapp.com/')

WebUI.click(findTestObject('Page_Home/btn_MakeAppointment'))

WebUI.setText(findTestObject('Page_Login/input_Username'), 'John Doe')
WebUI.setText(findTestObject('Page_Login/input_Password'), 'ThisIsNotAPassword')
WebUI.click(findTestObject('Page_Login/btn_Login'))

WebUI.selectOptionByLabel(findTestObject('Page_Appointment/select_Facility'), 'Hongkong CURA Healthcare Center', false)
WebUI.click(findTestObject('Page_Appointment/checkbox_Readmission'))
WebUI.click(findTestObject('Page_Appointment/radio_Medicaid'))
WebUI.setText(findTestObject('Page_Appointment/input_VisitDate'), '27/08/2025')
WebUI.setText(findTestObject('Page_Appointment/textarea_Comment'), 'Test automation Katalon Studio')
WebUI.click(findTestObject('Page_Appointment/btn_BookAppointment'))

WebUI.verifyTextPresent('Appointment Confirmation', false)

String facility = WebUI.getText(findTestObject('Page_Confirmation/text_ConfirmFacility'))
String date = WebUI.getText(findTestObject('Page_Confirmation/text_ConfirmDate'))

println("Facility: " + facility)
println("Visit Date: " + date)

WebUI.closeBrowser()
