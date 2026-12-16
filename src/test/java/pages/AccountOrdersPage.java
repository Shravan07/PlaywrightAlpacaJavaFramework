package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class AccountOrdersPage {

    private final Page page;

    public final Locator accountButton;
    public final Locator ordersButton;
    public final Locator rows;
    public final Locator assetCell;
    public final Locator orderTypeCell;
    public final Locator quantityCell;

    public String orderType;

    public AccountOrdersPage(Page page) {
        this.page = page;

        this.accountButton = page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Expand Account"));
        this.ordersButton = page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Orders"));
        this.rows = page.locator("table tr:has(td)");
        Locator firstOrderRow = rows.first();
        this.assetCell = firstOrderRow.locator("td").nth(1);
        this.orderTypeCell = firstOrderRow.locator("td").nth(2);
        this.quantityCell = firstOrderRow.locator("td").nth(5);
    }


    public void openOrders() {
        accountButton.click();
        ordersButton.click();
    }

    public void orderVerification(){
        openOrders();

        String asset = assetCell.innerText().trim();
        orderType = orderTypeCell.innerText().trim();
        orderType = orderType.split(" ")[0]; // Extracting the first word (e.g., "Limit" from "Limit Order")
        String quantity = quantityCell.innerText().trim();
        System.out.println("Asset: " + asset);
        System.out.println("Order Type: " + orderType);
        System.out.println("Quantity: " + quantity);
    }


}
