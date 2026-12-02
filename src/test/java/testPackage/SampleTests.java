package testPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.openqa.selenium.WebElement;

public class SampleTests {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        // Open Google Chrome
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    /**
     * Task 1
     * Open Google Chrome
     * Navigate to https://duckduckgo.com/
     * Assert that the page title is [Google]
     * Close Google Chrome
     */
    @Test
    public void sampleTest() {
        driver.get("https://duckduckgo.com/");
        String title = driver.getTitle();

        Assert.assertEquals(
                title,
                "DuckDuckGo - Protection. Privacy. Peace of mind."); // expected to Pass
    }

    /**
     * Task 2
     * Open Google Chrome
     * Navigate to https://duckduckgo.com/
     * Assert that the DuckDuckGo logo is displayed
     * Close Google Chrome
     */


    @Test
    public void logoIsDisplayedTest() {
        driver.get("https://duckduckgo.com/");

        WebElement logo = driver.findElement(
                By.cssSelector(".logo-horizontal_svg__savedLogo")
        );

        Assert.assertTrue(
                logo.isDisplayed(),
                "DuckDuckGo logo is not displayed"
        );
    }



    @AfterMethod
    public void tearDown() {
        // Close Google Chrome
        if (driver != null) {
            driver.quit();
        }
    }
}