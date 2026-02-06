package Basic_Programs;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Handling_AutoSuggestions_using_index {

	public static void main(String[] args) {
Browser browser= Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(300));
	Page page= browser.newPage();
	page.navigate("https://www.google.com");
	page.locator("textarea[name='q']").fill("chocolate");
	 page.waitForSelector("li.sbct"); // Wait for auto-suggestions
page.locator("li.sbct").nth(4).click();

	//page.close();
	//browser.close();
	}

}
