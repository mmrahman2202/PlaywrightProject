package loginProcess;

import java.nio.file.Paths;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class LoginOnce {
	
	
	String url="https://intellipaat.com/";
	String emil="mofiz@gmail.com";
	String pass="mofiz@2202";
    private Playwright playwright;
    private Browser browser;
    private BrowserContext browsercontext;
    private Page page;
    
    @Test
	public void alogin()  {
		playwright=Playwright.create();
		
		browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setChannel("chrome"));
        browsercontext=browser.newContext();
        page=browsercontext.newPage();
        page.navigate(url);
        page.click("a.login-myact");
        page.fill("input[name='log']", emil);
        page.fill("input[type='password']", pass);
        page.click("input#lwa_wp-submit");
        browsercontext.storageState(new BrowserContext.StorageStateOptions().setPath(Paths.get("applogin.json")));
        Locator myCourseLink = page.locator("a").filter(new Locator.FilterOptions().setHasText("My course")).first();
    	System.out.println(myCourseLink.innerText());
	}
	
    	
    	
    }

