package Basic_Programs;

import java.util.regex.Pattern;
import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class login_logout {
    public static void main(String[] args) {

        Playwright playwright = null;
        Browser browser = null;
        Page page = null;

        try {
            playwright = Playwright.create();

            
            browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000)
            );

            page = browser.newPage();
            page.navigate("https://www.saucedemo.com/");

            PlaywrightAssertions.assertThat(page).hasTitle("Swag Labs");

            page.getByPlaceholder("Username").fill("standard_user");
            page.getByPlaceholder("Password").fill("secret_sauce");
            //page.getByText("Login").nth(1).click();
            page.getByText("Login").last().click();
       

            PlaywrightAssertions.assertThat(
                    page.locator(".app_logo")
            ).containsText("Swag Labs");

            System.out.println("Login successful");

            // Logout
            page.locator("#react-burger-menu-btn").click();
            page.locator("#logout_sidebar_link").click();

            // Validate logout
            PlaywrightAssertions.assertThat(page)
                    .hasURL("https://www.saucedemo.com/");

            System.out.println("Logout successful");

            page.waitForTimeout(3000);

        } finally {
            if (page != null) page.close();
            if (browser != null) browser.close();
            if (playwright != null) playwright.close();
        }
    }
}
