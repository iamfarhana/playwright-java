package Basic_Programs;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;

public class Record_playbck_flow {

	public static void main(String[] args) {
		try (
				Playwright playwright = Playwright.create()) {
		      Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
		        .setHeadless(false));
		      BrowserContext context = browser.newContext();
		      Page page = context.newPage();
		      page.navigate("https://www.saucedemo.com/");
		     PlaywrightAssertions.assertThat(page.locator("[data-test=\"login-button\"]")).isVisible();
		      page.locator("[data-test=\"username\"]").click();
		      page.locator("[data-test=\"username\"]").fill("standard_user");
		      page.locator("[data-test=\"password\"]").click();
		      page.locator("[data-test=\"password\"]").fill("secret_sauce");
		      page.locator("[data-test=\"login-button\"]").click();
		    PlaywrightAssertions.assertThat(page.getByText("Swag Labs")).isVisible();
		      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Open Menu")).click();
		      page.locator("[data-test=\"logout-sidebar-link\"]").click();
		    }
		  }
	}
