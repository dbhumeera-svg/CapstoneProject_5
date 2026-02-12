package stepdefinition;

import base.CoreBaseTest;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.BrowserFactory;

import java.time.Duration;

public class TestHooks extends CoreBaseTest {

    @Before
    public void setUp() {
        BrowserFactory.initializeDriver();
        driver = BrowserFactory.getDriverInstance();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();
    }

    @After
    public void tearDown() {
        BrowserFactory.closeDriver();
    }
}
