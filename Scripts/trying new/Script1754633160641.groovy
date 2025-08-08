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
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil

WebUI.callTestCase(findTestCase('Login _New'), [:], FailureHandling.STOP_ON_FAILURE)

String ExcelFilePath = RunConfiguration.getProjectDir() + '/Excel data/Budgeting.xlsx'

String flag = findTestData('Budget/Budgeting').getValue('Budgetingflag', 1)

WebUI.delay(2)

Mobile.tap(findTestObject('Object Repository/Budgeting/btn_Budgeting tab'), 30)

if (flag.equalsIgnoreCase('FALSE')) {
    Mobile.tap(findTestObject('Object Repository/Budgeting/btn_set up new Budget'), 30)

    CustomKeywords.'data.WriteData.writeStringToExcel'(ExcelFilePath, 'sheet1', 1, 2, 'true')
} else {
    WebUI.delay(3)

    Mobile.swipe(500, 1400, 500, 500)

    Mobile.tap(findTestObject('Object Repository/Budgeting/btn_second setup new budget'), 0)
}

Mobile.tap(findTestObject('Object Repository/Budgeting/btn_Add icon'), 30)

String firstBudgetCount = Mobile.getAttribute(findTestObject('Budgeting/txt_get Total Budget'), 'contentDescription', 30)

println('First Total budget' + firstBudgetCount)

Mobile.tap(findTestObject('Object Repository/Budgeting/btn_Last Set Up Budget'), 30)

WebUI.delay(3)

String lastCountBudget = Mobile.getAttribute(findTestObject('Budgeting/txt_get last budget count'), 'contentDescription', 
    30)

println('last count of the total budget' + lastCountBudget)

CustomKeywords.'data.Validation.validateE'(firstBudgetCount, lastCountBudget)

String path = Mobile.takeScreenshot()

KeywordUtil.logInfo('Screenshot taken: ' + path)

WebUI.delay(2)

TestObject successMsgObj = findTestObject('Object Repository/Budgeting/txt_get Last Budget Success msg')

WebUI.waitForElementVisible(successMsgObj, 10)

WebUI.waitForElementPresent(successMsgObj, 10)

String successMsg =  Mobile.getAttribute(findTestObject('Budgeting/txt_get Last Budget Success msg'), 'contentDescription', 
    30)

println("Success message from console: " + successMsg)

WebUI.delay(2)

Mobile.tap(findTestObject('Login/btn_settings icon'), 30)

Mobile.delay(1)

Mobile.tap(findTestObject('Login/btn_signout'), 30)

Mobile.closeApplication()

