package tests;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class BaseTest {

    protected Playwright playwright;
    protected Browser browser;
    protected Page page;

    protected String browserName;
    protected String envName;
    protected String base_url;
    protected String username;
    protected String password;

    @BeforeMethod(alwaysRun = true)
    public void setUp() throws IOException {

        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
        prop.load(fis);
        username = prop.getProperty("username");
        password = prop.getProperty("password");

        //mvn clean test -Dbrowser=chrome
        //Below is Java Ternary Operator, if the system property is not null then it will take the value from mvn command else it will take the value from config.properties file.
        browserName = System.getProperty("browser")!=null ? System.getProperty("browser") : prop.getProperty("browser");

        //mvn test -PFramework -Dbrowser=chrome -Denv=qa
        envName = System.getProperty("env")!=null ? System.getProperty("env") : prop.getProperty("env");

        playwright = Playwright.create();

        if("firefox".equals(browserName)){
            //browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
            browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(true));
        } else if ("safari".equals(browserName)) {
            browser = playwright.webkit().launch();
        } else {
            //browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
            browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
        }

        page = browser.newPage();
        base_url = prop.getProperty(envName + ".baseurl");
    }


    @AfterMethod (alwaysRun = true)
    public void tearDown() {
        if (page != null) {
            page.close();
        }
        if (browser != null) {
            browser.close();
        }
        if (playwright != null) {
            playwright.close();
        }
    }


}
