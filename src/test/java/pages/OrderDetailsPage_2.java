package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class OrderDetailsPage_2 {
    private final Page page;

    private static final String searchEquity_edit = "Search by symbol...";
    private static final String equity_text = "//div[text()='Microsoft Corporation Common Stock']";
    private static final String quantity_edit = "#quantity";
    private static final String orderType_edit = "#orderType";


    public OrderDetailsPage_2(Page page){
        this.page = page;
        }

    public void enterOrderDetails(){
        //Step2: Enter Order Details
        page.locator("form").getByPlaceholder(searchEquity_edit).fill("MSFT");
        page.locator(equity_text).click();
        page.locator(quantity_edit).fill("2");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Market")).click();
        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("Limit").setExact(true)).click();

        page.locator("input[name='limitPrice']").fill("359");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("DAY")).click();
        page.getByText("GTC", new Page.GetByTextOptions().setExact(true)).click();
        page.waitForTimeout(2000);
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Buy")).click();
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Submit Order")).click();

    }


}
