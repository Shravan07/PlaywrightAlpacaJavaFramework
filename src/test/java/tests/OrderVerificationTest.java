package tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.AccountOrdersPage;
import pages.LoginPage;
import pages.OrderDetailsPage;
import utils.DataProviderUtil;

import java.io.IOException;
import java.util.HashMap;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class OrderVerificationTest extends BaseTest {

    @DataProvider(name = "orderDetailsData")
    public Object[][] orderDetailsData() throws IOException {

        return DataProviderUtil.getJsonDataToMap("/src/test/resources/orderDetailsData.json");
    }

    @Test(groups = "Regression", dataProvider = "orderDetailsData", description = "Verify Order Placement")
    public void testOrderVerification(HashMap<String, String> data) {

        LoginPage loginPage = new LoginPage(page, base_url, username, password);
        OrderDetailsPage orderDetailsPage = loginPage.loginToApplication();
        assertThat(page).hasTitle("Alpaca – Dashboard");
        System.out.println("Logged in successfully with user: " + username);
        System.out.println("Title of the page is: " + page.title());

        orderDetailsPage.enterOrderDetails(data.get("symbol"), data.get("quantity"), data.get("limitPrice"));
        assertThat(orderDetailsPage.orderConfirmation).isVisible();

        AccountOrdersPage accountOrdersPage = new AccountOrdersPage(page);
        accountOrdersPage.orderVerification();
        assertThat(accountOrdersPage.assetCell).hasText(data.get("symbol"));
        Assert.assertEquals(accountOrdersPage.orderType, "Limit", "Order type does not match");
        assertThat(accountOrdersPage.quantityCell).hasText(data.get("quantity"));

    }


}
