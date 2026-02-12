package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CoreBaseTest {

    protected static WebDriver driver;
    protected static WebDriverWait wait;

    public static WebDriver fetchDriver() {
        if (driver != null) {
            driver.manage().window().maximize();
        }
        return driver;
    }

    public static WebDriverWait fetchWait() {
        return wait;
    }
}
