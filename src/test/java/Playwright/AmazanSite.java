package Playwright;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;

public class AmazanSite {

	public static void main(String[] args) {
		Playwright playwright=Playwright.create();
		
		Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions()
				.setHeadless(false)
				.setChannel("msedge"));
		BrowserContext context=browser.newContext();
		context.pages().size();
		Page page=context.newPage();
		
		page.navigate("https://www.amazon.com");
		
		if (page.getByText("Your Account").isVisible()) {
           System.out.println("Logo is visible");
           page.getByText("Your Account").click();
		}
		
		String str=page.title();
		System.out.println("Title of the page: " + str);
		
		//page.locator(span:has-text('Hello, sign in')).click();
		page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Hello, sign in Account & Lists")).click();
				//,{name:'Hello, sign in Account & List'}).click();
		
		//page.getByTestId("ap_email_login").fill("mofiz_52@yahoo.com");
		page.getByLabel("Enter your mobile number or email").fill("mofiz_52@yahoo.com");
		//context.close();
		//page.close();
		//playwright.close();
		
		
		

	}

}
