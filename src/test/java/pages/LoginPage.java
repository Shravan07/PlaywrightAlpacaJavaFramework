package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginPage {
    private final Page page;
    String base_url;
    private final String username;
    private final String password;

    public final Locator username_edit;
    public final Locator password_edit;
    public final Locator signIn_button;

    public LoginPage(Page page, String baseUrl, String username, String password) {
        this.page = page;
        this.base_url = baseUrl;
        this.username = username;
        this.password = password;

        this.username_edit = page.getByPlaceholder("Enter your email");
        this.password_edit = page.getByPlaceholder("Enter password");
        this.signIn_button = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign in"));
    }


    public OrderDetailsPage loginToApplication(){
        page.navigate(base_url);
        System.out.println("Title of the page: " + page.title());
        //assertThat(page).hasTitle("Alpaca – Crypto, Stock Trading API");
        assertThat(page).hasTitle("Alpaca - Login");

        //Step1: Login
        username_edit.fill(username);
        password_edit.fill(password);
        signIn_button.click();

        return new OrderDetailsPage(page);

    }
}
