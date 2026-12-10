
package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FirstSeleniumTest extends BaseTest {

    @Test
    public void launchBrowser() {

        driver.get("https://www.google.com");

        String actualTitle = driver.getTitle();

        System.out.println("Page Title: " + actualTitle);

        Assert.assertEquals(actualTitle, "Google");
    }
}
