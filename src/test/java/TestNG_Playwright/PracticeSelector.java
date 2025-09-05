package TestNG_Playwright;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class PracticeSelector {
	
	private String baseurl="https://selectorshub.com/xpath-practice-page/";
	private Playwright playwright;
	private Browser browser;
	private BrowserContext browsercontext;
	private Page page;
	
	@BeforeClass
	public void setup() {
		playwright=Playwright.create();
		browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setChannel("chrome"));
	}
	@AfterClass
	public void teardown() {
		playwright.close();
		
	}
   @BeforeMethod
	public void openBrowserContext() {
		browsercontext=browser.newContext();
		page=browsercontext.newPage();
		page.navigate(baseurl);
	}
	@AfterMethod
	public void closeBrowserContext() {
		browsercontext.close();
		page.close();
	}
	@Test
	public void launchBrowserTest() {
		
		String str=page.title();
		System.out.println("Title of the page: " + str);
		
	}
    @Test
	public void fillData() {
    	//page.navigate(baseurl);
    	page.getByTitle("Email").click();
        page.getByTitle("Email").fill("mofiz@gmail.com");
       // page.locator("//*[@id=\"shub96\"]").fill("Mofiz@gmail.com");
        page.locator("//*[@id=\"pass\"]").click();
        page.locator("//*[@id=\"pass\"]").fill("Mofiz1234");
       // page.locator("//input[@id='UserEmail']").fill("mofiz@gamil.com");
	}
}
