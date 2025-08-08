package data
import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile

class TakeScreenshots {
	@Keyword
	def captureStep(String name) {
		String path = "Reports/" + name + ".png"
		Mobile.takeScreenshot(path)
	}
}