package Playwright;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import java.util.*;

public class Example {
  public static void main(String[] args) {
    try (Playwright playwright = Playwright.create()) {
      Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
        .setHeadless(false));
      BrowserContext context = browser.newContext();
      Page page = context.newPage();
      page.navigate("https://naveenautomationlabs.com/");
     // page.waitForLoadState(LoadState.NETWORKIDLE);
      //page.locator("#menu-item-2612").getByRole(AriaRole.LINK, new Locator.GetByRoleOptions().setName("API/WebServices – BackEnd")).click();
      page.waitForTimeout(2000);
      page.locator("#menu-item-392").getByRole(AriaRole.LINK, new Locator.GetByRoleOptions().setName("Welcome to Naveen")).click();
      page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("1. What is TestNG and How to")).click();
      page.locator("#menu-item-2085").getByRole(AriaRole.LINK, new Locator.GetByRoleOptions().setName("Schedule Meeting with Naveen")).click();
      Page page1 = page.waitForPopup(() -> {
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Automation For Manual Testers")).click();
      });
    }
  }
}