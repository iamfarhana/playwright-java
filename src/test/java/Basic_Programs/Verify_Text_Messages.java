package Basic_Programs;

import org.testng.Assert;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Verify_Text_Messages {
	public static void main(String[] args) {
	Browser browser=Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(500));
Page page =browser.newPage();
page.navigate("https://www.saucedemo.com/");
page.locator(".submit-button.btn_action").click();
String expectedmsg="Epic sadface: Username is required";
//String msg=page.locator("error-message-container error").textContent();
String actualmsg=page.locator(".error-message-container.error").textContent();
Assert.assertEquals(actualmsg,expectedmsg);
System.out.println("Error msg is verified successfully! ");

Assert.assertTrue(actualmsg.contains("Username is required"));
System.out.println("Error msg is verified successfully via boolean expressions ! ");

page.close();
browser.close();
	}

}
