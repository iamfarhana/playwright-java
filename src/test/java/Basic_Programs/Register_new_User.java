package Basic_Programs;

import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class Register_new_User {

    public static void main(String[] args) {

        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(false)
                        .setSlowMo(1000)
        );

        Page page = browser.newPage();

        // Navigate
        page.navigate("https://www.facebook.com/");

        // Click Create New Account
        page.getByText("Create new account").click();
        
//        page.pause();

        // Wait for signup form
        
        page.waitForSelector("input[name='firstname']");

        // Assertions
        PlaywrightAssertions.assertThat(
                page.locator("input[name='firstname']")
        ).isVisible();

        // Fill form
        page.locator("input[name='firstname']").fill("Testing");
        page.locator("input[name='lastname']").fill("Test");

        // Date of birth
        page.selectOption("select[name='birthday_day']", "28");
        page.selectOption("select[name='birthday_month']", "4");
        page.selectOption("select[name='birthday_year']", "2002");

        // Gender
        page.locator("xpath=//input[@value='1']").click();
        PlaywrightAssertions.assertThat(
                page.locator("xpath=//input[@value='1']")
        ).isChecked();

        // Email & password
        page.locator("input[name='reg_email__']").fill("testing@gmail.com");
        page.locator("input[name='reg_passwd__']").fill("testing@1234");

        // Sign Up button
        page.getByText("Sign Up").click();
        page.waitForTimeout(3000);

        // Cleanup
        page.close();
        browser.close();
        playwright.close();
    }
}
