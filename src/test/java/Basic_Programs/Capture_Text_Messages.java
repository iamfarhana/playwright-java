package Basic_Programs;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Capture_Text_Messages {
	public static void main(String[] args) {
	Browser browser=Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(300));
Page page =browser.newPage();
page.navigate("https://www.saucedemo.com/");
page.locator(".submit-button.btn_action").click();
String expected="Epic sadface: Username is required";
//String msg=page.locator("error-message-container error").textContent();
String msg=page.locator(".error-message-container.error").textContent();
System.out.println("Error message " + msg);
String msg1 =page.locator(".error-message-container.error").innerText();
System.out.println("Error via innerText method is " + msg1);
String msg2= (String) page.evaluate("document.getElementsByClassName('error-message-container')[0].textContent");
System.out.println("Error via JS method is " + msg2);
page.close();
browser.close();
	}

}
