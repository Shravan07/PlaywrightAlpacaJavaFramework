package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class OrderDetailsPage {

    private final Page page;

    public final Locator searchEquityInput;
    public final Locator equityResult;
    public final Locator quantityInput;
    public final Locator orderTypeButton;
    public final Locator limitOption;
    public final Locator limitPriceInput;
    public final Locator durationButton;
    public final Locator gtcOption;
    public final Locator buyButton;
    public final Locator submitOrderButton;
    public final Locator orderConfirmation;

    public OrderDetailsPage(Page page) {
        this.page = page;

        this.searchEquityInput =
                page.locator("form").getByPlaceholder("Search by symbol...");
        this.equityResult =
                page.locator("//div[text()='Microsoft Corporation Common Stock']");
        this.quantityInput = page.locator("#quantity");
        this.orderTypeButton = page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Market")
        );
        this.limitOption = page.getByRole(
                AriaRole.OPTION,
                new Page.GetByRoleOptions().setName("Limit").setExact(true)
        );
        this.limitPriceInput = page.locator("input[name='limitPrice']");
        this.durationButton = page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("DAY")
        );
        this.gtcOption =
                page.getByText("GTC", new Page.GetByTextOptions().setExact(true));
        this.buyButton = page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Buy")
        );
        this.submitOrderButton = page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Submit Order")
        );
        this.orderConfirmation = page.getByText(
                "Your order has been placed successfully",
                new Page.GetByTextOptions().setExact(true)
        );
    }

    public void enterOrderDetails(String symbol, String quantity, String limitPrice) {
        searchEquityInput.fill(symbol);
        equityResult.click();
        quantityInput.fill(quantity);
        orderTypeButton.click();
        limitOption.click();
        limitPriceInput.fill(limitPrice);
        durationButton.click();
        gtcOption.click();
        buyButton.click();
        submitOrderButton.click();
    }





}
