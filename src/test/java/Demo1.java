import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Demo1 {

    Playwright playwright;
    Browser browser;
    Page page;

    @Test
    public void setUp(){
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        page = browser.newPage();

        page.navigate("https://app.alpaca.markets/account/login");

        //Login
        page.getByPlaceholder("Enter your email").fill("shashibs07@gmail.com");
        page.getByPlaceholder("Enter password").fill("Shashibs@2026");
        page.getByRole(com.microsoft.playwright.options.AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign in")).click();

        //Enter Order Details
        page.locator("form").getByPlaceholder("Search by symbol...").fill("MSFT");
        page.locator("//div[text()='Microsoft Corporation Common Stock']").click();
        page.locator("#quantity").fill("2");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Market")).click();
        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("Limit").setExact(true)).click();

        page.locator("input[name='limitPrice']").fill("359");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("DAY")).click();
        //page.getByRole(AriaRole.LISTBOX).getByText("GTC", new Locator.GetByTextOptions().setExact(true)).click();
        page.getByText("GTC", new Page.GetByTextOptions().setExact(true)).click();
        //page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("GTC").setExact(true)).click();
        page.waitForTimeout(5000);
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Buy")).click();
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Submit Order")).click();

        Locator orderConfirmation = page.getByText("Your order has been placed successfully", new Page.GetByTextOptions().setExact(true));
        assertThat(orderConfirmation).isVisible();

        //Verification of Order Details
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Expand Account")).click();
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Orders")).click();

        Locator rows = page.locator("table tr:has(td)");

        String asset = rows.first().locator("td").nth(1).innerText().trim();
        String orderType = rows.first().locator("td").nth(2).innerText().trim();
        String quantity = rows.first().locator("td").nth(5).innerText().trim();
        System.out.println("Asset: " + asset);
        System.out.println("Order Type: " + orderType);
        System.out.println("Quantity: " + quantity);

    }

}
