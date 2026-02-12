package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LandingPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By responsiveMenuButton =
            By.cssSelector("button.wp-block-navigation__responsive-container-open");

    private By mainMenuItem =
            By.cssSelector("li.wp-block-navigation-item.has-child");

    private By expandSubMenu =
            By.xpath("//*[@id=\"modal-1-content\"]/ul/li[4]/a/span");

    private By getWpLink =
            By.cssSelector("a.global-header__desktop-get-wordpress");

    private By downloadWpOption =
            By.xpath("//a[contains(text(),'Download WordPress')]");

    private By communityOption =
            By.xpath("//span[text()='Community']");

    private By photoDirectoryOption =
            By.xpath("//span[text()='Photo Directory']");

    public LandingPage(WebDriver driver, WebDriverWait wait) {  
        this.driver = driver;
        this.wait = wait;
    }

    public void openMenuIfPresent() {
        try {
            WebElement menu = driver.findElement(responsiveMenuButton);
            if (menu.isDisplayed()) {
                menu.click();
            }
        } catch (NoSuchElementException ignored) {
        }
    }

    public void expandSubMenu() {

        WebElement parent =
                wait.until(ExpectedConditions.visibilityOfElementLocated(mainMenuItem));

        WebElement expandBtn = parent.findElement(expandSubMenu);

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", expandBtn);

        expandBtn.click();
    }

    public void clickGetWp() {
        WebElement link =
                wait.until(ExpectedConditions.elementToBeClickable(getWpLink));
        link.click();
    }

    public void hoverDownloadOption() {
        WebElement download =
                wait.until(ExpectedConditions.visibilityOfElementLocated(downloadWpOption));

        new Actions(driver).moveToElement(download).perform();
    }

    public void goToPhotoDirectory() {
        WebElement community =
                wait.until(ExpectedConditions.elementToBeClickable(communityOption));
        community.click();

        WebElement photoDir =
                wait.until(ExpectedConditions.elementToBeClickable(photoDirectoryOption));
        photoDir.click();
    }
}
