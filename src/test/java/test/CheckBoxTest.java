package test;

import java.lang.invoke.MethodHandles;
import java.time.Duration;

import page.CheckBoxPage;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckBoxTest extends BaseTest {
    private static final Logger log = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    @Test(groups = {"smoke"})
    public void testCheckBox() {
        try {
            log.debug("[TEST] Navigate to page 'https://demoqa.com/'");
            driver.get("https://demoqa.com");

            CheckBoxPage sendCheckBoxPage = new CheckBoxPage(driver);
            sendCheckBoxPage.moveToElement(sendCheckBoxPage.getElementsPageLink());

            log.debug("[TEST] Click on 'Elements' section and verify you are navigated to Elements page");
            sendCheckBoxPage.clickElementsSection();
            Assert.assertEquals(driver.getCurrentUrl(), "https://demoqa.com/elements");

            log.debug("[TEST] Click on 'Check Box' tab and verify Check Box form appeared");
            if (!sendCheckBoxPage.isCheckBoxVisible()) {
                sendCheckBoxPage.clickElementsTab();
            }

            sendCheckBoxPage.clickCheckBox();

            log.debug("[TEST] Click on 'Check Box' tab and verify you are navigated to checkbox page");
            Assert.assertEquals(driver.getCurrentUrl(), "https://demoqa.com/checkbox");

            log.debug("[TEST] Additional visual verification");
            Assert.assertTrue(sendCheckBoxPage.isHeaderVisible());

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
            wait.until(ExpectedConditions.visibilityOf(sendCheckBoxPage.getCheckBoxButton()));

            sendCheckBoxPage.clickOnCheckBoxButton();

            sendCheckBoxPage.isCheckBoxResultDivVisible();
            driver.quit();
        } finally {
            driver.quit();
        }
    }
}