package alert_prompt_comfirm;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class AlertPrompAndConfirm {

	public static void main(String[] args) {

    String url="https://the-internet.herokuapp.com/javascript_alerts";
    Playwright playwright;
    Browser browser;
    Page page;
     
    playwright=Playwright.create();
    browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setChannel("chrome"));
    page=browser.newPage();
    page.navigate(url);
    page.onDialog(dialog ->{
    	    System.out.println(dialog.message());
            dialog.accept("Hi you accept the prompt condition");  
            }
    		);
    page.click("//button[text()='Click for JS Alert']");
   String text= page.textContent("#result");
   System.out.println(text);
    page.click("//button[text()='Click for JS Confirm']");
    text= page.textContent("#result");
    System.out.println(text);
    page.click("//button[text()='Click for JS Prompt']");
   text= page.textContent("#result");
    System.out.println(text);
    
    
	}

}
