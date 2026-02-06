package Basic_Programs;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Handling_Auto_Suggestions {

	public static void main(String[] args) {
Browser browser= Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(300));
	Page page= browser.newPage();
	page.navigate("https://www.google.com");
	page.locator("textarea[name='q']").fill("chocolate");
	 page.waitForSelector("li.sbct"); // Wait for auto-suggestions
	Locator locator=page.locator("li.sbct");
	System.out.println(locator.count());
	for(int i=0;i<locator.count();i++) {
		String text =locator.nth(i).innerText();
		System.out.println(text);
	
		if(text.toLowerCase().contains("cake")) {
			locator.nth(i).click();
			break;
		}
	}
	page.close();
	browser.close();
	}

}
