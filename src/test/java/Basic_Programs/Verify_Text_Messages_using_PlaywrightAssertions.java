package Basic_Programs;

import java.util.regex.Pattern;

import org.testng.Assert;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class Verify_Text_Messages_using_PlaywrightAssertions {
	public static void main(String[] args) {
	Browser browser=Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(500));
Page page =browser.newPage();
page.navigate("https://www.saucedemo.com/");
page.locator(".submit-button.btn_action").click();
String expectedmsg="Epic sadface: Username is required";
PlaywrightAssertions.assertThat(page.locator(".error-message-container.error")).containsText("Epic sadface: Username is required");
System.out.println("Error msg verified...");
PlaywrightAssertions.assertThat(page.locator(".error-message-container.error")).containsText(Pattern.compile("required"));
System.out.println("Error msg verified partial keywords...");
page.close();
browser.close();
	}

}
