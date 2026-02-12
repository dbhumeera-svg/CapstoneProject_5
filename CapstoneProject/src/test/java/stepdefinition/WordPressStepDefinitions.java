package stepdefinition;

import base.CoreBaseTest;
import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.LandingPage;
import pages.DownloadSectionPage;
import pages.PhotoGalleryPage;

public class WordPressStepDefinitions extends CoreBaseTest {

    LandingPage landing;
    DownloadSectionPage download;
    PhotoGalleryPage gallery;

    @Given("the user launches the browser")
    public void launchBrowser() {
        landing = new LandingPage(driver, wait);
        download = new DownloadSectionPage(driver, wait);
        gallery = new PhotoGalleryPage(driver);
    }

    @And("the user navigates to the WordPress website")
    public void navigateToWebsite() {
        driver.get("https://wordpress.org/");
        Assert.assertTrue(driver.getTitle().contains("WordPress"),
                "Website title does not contain WordPress");
    }

    @When("the user opens the responsive menu if available")
    public void openResponsiveMenu() {
        landing.openMenuIfPresent();
    }

    @And("the user expands the submenu")
    public void expandSubMenu() {
        landing.expandSubMenu();
    }

    @Then("the page title should contain {string}")
    public void verifyPageTitle(String expectedTitle) {
        Assert.assertTrue(driver.getTitle().contains(expectedTitle),
                "Page title does not contain expected value");
    }

    @When("the user selects Get WordPress option")
    public void clickGetWordPress() {
        landing.clickGetWp();
    }

    @Then("the page heading should be {string}")
    public void verifyPageHeading(String expectedHeading) {
        Assert.assertEquals(download.retrieveHeadingText(), expectedHeading,
                "Heading text does not match expected value");
    }

    @When("the user navigates to the Photo Directory section")
    public void navigateToPhotoDirectory() {
        landing.goToPhotoDirectory();
    }

    @Then("photos should be displayed")
    public void verifyPhotosDisplayed() {
        Assert.assertTrue(gallery.isPhotoListVisible(),
                "Photos are not displayed in Photo Directory");
    }

    @When("the user searches photos with keyword {string}")
    public void searchPhotos(String keyword) {
        gallery.searchForPhoto(keyword);
    }

    @And("the user clicks the first photo")
    public void clickFirstPhoto() {
        gallery.selectFirstPhoto();
    }

    @Then("the alternative text should contain {string}")
    public void verifyAltText(String expectedText) {
        String actualAltText = gallery.fetchAltText();
        Assert.assertTrue(actualAltText.toLowerCase().contains(expectedText.toLowerCase()),
                "Expected keyword not found in alternative text");
    }
}
