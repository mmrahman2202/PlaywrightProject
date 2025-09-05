package Playwright;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Page;

public class ShadowDomElements {

	public static void main(String[] args) {

    Playwright playwright = Playwright.create();
    Browser browser= playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
    Page page=browser.newPage();
    page.navigate("https://books-pwakit.appspot.com/");
    // Accessing the shadow DOM
     page.locator("book-app[apptitle='BOOKS'] #input").fill("books");
     page.locator("book-app[apptitle='BOOKS'] #input").press("Enter");
    
     String test=page.locator("book-app[apptitle='BOOKS'] .books-desc").textContent();
     System.out.println("Text from shadow DOM: " + test);
     String aboutAuth=page.getByText("Library Books").textContent();
     System.out.println("Text from shadow DOM: " + aboutAuth);
    String htmlText= page.getByText("Books for Boys and Girls").innerHTML();
    System.out.println("HTML Text: " + htmlText);
     page.close();
     playwright.close();

	}

}
