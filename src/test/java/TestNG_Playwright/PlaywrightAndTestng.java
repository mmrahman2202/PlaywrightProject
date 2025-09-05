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
import com.microsoft.playwright.options.AriaRole;

public class PlaywrightAndTestng {
	
	private Playwright playwright;
	private String baseURL="https://www.amazon.com";
	private Browser browser;
	private BrowserContext context;
	private Page page;
	
	
	@BeforeClass
	public void setup() {
		
     playwright=Playwright.create();
     browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setChannel("chrome"));
	}
    @AfterClass
	public void teardown() {
		playwright.close();
		context.close();
	}
    @BeforeMethod
    public void launchBrowser() {
    	
    context=browser.newContext();
    page=context.newPage();
    page.navigate(baseURL);
    }
    @AfterMethod
    public void closeBrowser() {
    	context.close();
    }
    @Test
	public void homePage() {
		
		String str=page.title();
		System.out.println("Title of the page: " + str);
	}
    @Test
	public void loginPage() {
    	//page.navigate(baseURL);
    	page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Hello, sign in Account & Lists")).click();   
        page.getByLabel("Enter your mobile number or email").fill("mofiz_52@yahoo.com");
	}
}
