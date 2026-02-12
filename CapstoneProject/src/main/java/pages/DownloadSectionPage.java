package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DownloadSectionPage {

    private WebDriver driver;
    private WebDriverWait wait;
    private By pageHeading = By.tagName("h1");
    public DownloadSectionPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public String retrieveHeadingText() {
        WebElement element =
                wait.until(ExpectedConditions.visibilityOfElementLocated(pageHeading));
        return element.getText();
    }
}
