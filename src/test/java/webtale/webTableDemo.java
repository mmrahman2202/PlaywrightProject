package webtale;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class webTableDemo {
	
	private String baseurl="https://primeng.org/lts";
	private Playwright playwright;
	private Browser browser;
	private BrowserContext browsercontext;
	private Page page;
	
	@BeforeClass
	private void setup() {
		playwright = Playwright.create();
		browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setChannel("chrome"));
	}
	    @AfterClass
   public void teaedown() {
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

		String str = page.title();
		System.out.println("Title of the page: " + str);

	}
	 @Test
	public void getWebTableData() {
    	Locator webtab=page.locator("table.doc-table >> tr");
    	int rowcount=webtab.count();
    	System.out.println("Row count is: "+rowcount);
    	webtab.locator(":scope").allInnerTexts().forEach(e -> System.out.println(e));
    	System.out.println("===================================");
    	webtab.nth(2).locator("td").allInnerTexts().forEach(e -> System.out.println(e));
	}
}
