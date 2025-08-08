import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject

// Start App
Mobile.startApplication('C:\\Users\\vishnub\\Downloads\\89 (1).apk', true)

// First Login Tap
Mobile.tap(findTestObject('Login/btn_first Login'), 30)

// Set Username via direct XPath
TestObject usernameField = new TestObject()

usernameField.addProperty('xpath', ConditionType.EQUALS, '//android.widget.EditText[1]')

Mobile.setText(usernameField, '970849427', 30)

// Hide keyboard to shift focus
Mobile.hideKeyboard()

// Small wait to allow screen to be ready
Mobile.delay(2)

// Set Password via direct XPath
TestObject passwordField = new TestObject()

passwordField.addProperty('xpath', ConditionType.EQUALS, '//android.widget.EditText[2]')

Mobile.setText(passwordField, 'Qasmi@123', 30)

// Tap Login
Mobile.tap(findTestObject('Login/btn_second Login'), 30)

// Tap Settings & Sign Out
Mobile.delay(4)

Mobile.tap(findTestObject('Login/btn_settings icon'), 30)

Mobile.delay(3)

Mobile.tap(findTestObject('Login/btn_signout'), 30)

// Close App
Mobile.closeApplication()

