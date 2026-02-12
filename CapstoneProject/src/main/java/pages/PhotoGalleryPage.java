package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.util.List;
import java.time.Duration;

public class PhotoGalleryPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By searchField = By.xpath("//input[@placeholder='Search photos']");
    private By searchIcon = By.xpath("(//button[@aria-label='Search'])[2]");
    private By photoItems = By.xpath("//ul[contains(@class,'wp-block-post-template')]//li//a");
    private By altTextSection = By.xpath("//p[span[text()='Alternative Text:']]");

    public PhotoGalleryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void searchForPhoto(String keyword) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(searchField));
        input.clear();
        input.sendKeys(keyword);

        driver.findElement(searchIcon).click();

        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(photoItems, 0));
    }

    public void selectFirstPhoto() {
        List<WebElement> items = driver.findElements(photoItems);
        if (items.isEmpty()) {
            throw new NoSuchElementException("No photos available.");
        }
        items.get(0).click();
    }

    public String fetchAltText() {
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,400);");
        WebElement altElement =
                wait.until(ExpectedConditions.visibilityOfElementLocated(altTextSection));
        return altElement.getText();
    }

    public boolean isPhotoListVisible() {
        return !driver.findElements(photoItems).isEmpty();
    }
}
