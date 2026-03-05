package tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import pages.GoogleHomePage;
import utils.DriverFactory;

public class CrossBrowserTests {
	private WebDriver driver;

    @Test
    public void testOnChrome() {
        driver = DriverFactory.getDriver("chrome");
        driver.get("https://www.google.com");
        GoogleHomePage google = new GoogleHomePage(driver);
        Assert.assertTrue(google.isSearchBoxDisplayed(), "Search box not displayed on Chrome");
        google.searchFor("Amazon");
        //Assert.assertTrue(driver.getTitle().contains("Amazon"), "Title check failed on Chrome");
    }

    @Test
    public void testOnFirefox() {
        driver = DriverFactory.getDriver("firefox");
        driver.get("https://www.google.com");
        GoogleHomePage google = new GoogleHomePage(driver);
        Assert.assertTrue(google.isSearchBoxDisplayed(), "Search box not displayed on Firefox");
        google.searchFor("Amazon");
        //Assert.assertTrue(driver.getTitle().contains("Amazon"), "Title check failed on Firefox");
    }

    @Test
    public void testOnEdge() {
        driver = DriverFactory.getDriver("edge");
        driver.get("https://www.google.com");
        GoogleHomePage google = new GoogleHomePage(driver);
        Assert.assertTrue(google.isSearchBoxDisplayed(), "Search box not displayed on Edge");
        google.searchFor("Amazon");
        //Assert.assertTrue(driver.getTitle().contains("Amazon"), "Title check failed on Edge");
    }

    @AfterMethod
    public void afterEachTest() {
        if (driver != null) {
            driver.quit();
        }
    }
}
