package Basic_Programs;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
public class Navigate {
	public static void main(String[] args) {
Playwright pw = Playwright.create();
BrowserType browsertype=pw.chromium();
Browser browser = browsertype.launch();
Page page=browser.newPage();
page.navigate("https://www.saucedemo.com/");
String title=page.title();
System.out.println("Title is " + title);
page.close();
browser.close();
pw.close();
	}

}
