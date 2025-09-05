package Playwright;

import java.nio.file.Paths;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Page.GetByRoleOptions;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Tracing;
import com.microsoft.playwright.options.AriaRole;

public class PlaywrightDemo1 {

	public static void main(String[] args) {
	
	Browser	playwright=Playwright.create().chromium().launch(new LaunchOptions().setHeadless(false));
	//playwright.newContext();		
	 BrowserContext context=playwright.newContext();
	 
	// Start tracing before creating / navigating a page.
	 context.tracing().start(new Tracing.StartOptions()
	   .setScreenshots(true)
	   .setSnapshots(true)
	   .setSources(true));
	Page page= context.newPage();
	//Page page=playwright.newPage(); 
	page.navigate("https://www.amazon.com");
	//page.getByAltText("Continue shopping").click();
	page.getByPlaceholder("Search Amazon").fill("Platwright Java");
	page.waitForTimeout(2000);
	page.locator("input[id='nav-search-submit-button']").press("Enter");
	//Locator lot=page.getByPlaceholder("Search Amazonr");
	//lot.press("Enter");
	
	//page.locator("input[name='q']").fill("Playwright Java");
	//page.locator("input[name='btnK']").first().check();
	//page.locator("input[name='btnK']").click();
	page.waitForTimeout(2000);
   
	String title = page.title();
	System.out.println("Page title is: " + title);

	//page.close();
	//playwright.close();

	System.out.println("Playwright demo completed.");
	//Locator element=page.getByRole(AriaRole.BUTTON);
	Locator element=page.locator("//a");
	System.out.println("Total elements found: " + element.count());
	/*
	 * for (int i=0; i<element.count();i++) { //element.nth(i).hover();
	 * element.nth(i).getAttribute("class");
	 * System.out.println(element.nth(i).textContent()); }
	 */
	for (Locator ele : element.all()) {
		System.out.println(ele.textContent());
	}
       
	
	//playwright.newContext().tracing().stop(new com.microsoft.playwright.Tracing.StopOptions().setPath(Paths.get("trace.zip")));
	page.close();
	
	
	// Stop tracing and export it into a zip archive.
	context.tracing().stop(new Tracing.StopOptions()
	  .setPath(Paths.get("trace.zip")));
	
	}
	   
}
	
