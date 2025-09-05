package loginProcess;

import java.nio.file.Paths;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class NexttimeLogin {

	public static void main(String[] args) {
		
		Playwright playwright=Playwright.create();
    	Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setChannel("chrome"));
    	BrowserContext browsercontext =browser.newContext(new Browser.NewContextOptions().setStorageStatePath(Paths.get("applogin.json")));
    	Page page =browsercontext.newPage();
    	page.navigate("https://intellipaat.com/");
    	
    	Locator myCourseLink = page.locator("a").filter(new Locator.FilterOptions().setHasText("My course")).first();
    	System.out.println(myCourseLink.innerText());

	}

}
