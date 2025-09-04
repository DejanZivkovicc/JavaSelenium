package test;

import java.lang.invoke.MethodHandles;
import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;
import page.TextBoxPage;

public class TextBoxTest extends BaseTest {
    private static final Logger log = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    @Test(groups = {"smoke"})
    public void testTextBox(){
        try {
            String nameInput = "Ime i Prezime";
            String emailInput = "nekoIme@mailServer.com";
            String currentAddressInput = "Trenutna adresa 140/3";
            String permanentAddressInput = "Stalna adresa 3/140";

            log.debug("[TEST] Navigate to page 'https://demoqa.com/'");
            driver.get("https://demoqa.com");

            TextBoxPage sendTextBoxPage = new TextBoxPage(driver);
            sendTextBoxPage.moveToElement(sendTextBoxPage.getElementsPageLink());

            log.debug("[TEST] Click on 'Elements' section and verify you are navigated to Elements page");
            sendTextBoxPage.clickElementsSection();
            Assert.assertEquals(driver.getCurrentUrl(), "https://demoqa.com/elements");

            log.debug("[TEST] Click on 'Text Box' tab and verify Text Box form appeared");
            if (!sendTextBoxPage.isTextBoxVisible()) {
                sendTextBoxPage.clickElementsTab();
            }

            sendTextBoxPage.clickTextBox();

            log.debug("[TEST] Checking are we on the corresponding page");
            Assert.assertEquals(driver.getCurrentUrl(), "https://demoqa.com/text-box");

            log.debug("[TEST] Additional visual checking");
            Assert.assertTrue(sendTextBoxPage.isHeaderVisible());

            // Enter full name
            sendTextBoxPage.enterFullName(nameInput);

            // Enter email
            sendTextBoxPage.enterEmail(emailInput);

            // Enter address
            sendTextBoxPage.enterCurrentAddress(currentAddressInput);

            // Enter permanent address
            sendTextBoxPage.enterPermanentAddress(permanentAddressInput);

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
            wait.until(ExpectedConditions.visibilityOf(sendTextBoxPage.getCurrentAddressInput()));
            sendTextBoxPage.moveToElement(sendTextBoxPage.getCurrentAddressInput());

            // Click submit
            sendTextBoxPage.moveToElement(sendTextBoxPage.getSubmitButton());

            sendTextBoxPage.clickSubmit();
            log.debug("[TEST] Checking is there a button to click&send our credentials");
            Assert.assertTrue(sendTextBoxPage.isSubmittedDivBoxVisible());

            log.debug("[TEST] Sent data for full name should be visible and accurate");
            Assert.assertTrue(sendTextBoxPage.isSubmittedNameVisible());
            Assert.assertEquals(sendTextBoxPage.getSubmittedNameText(), "Name:" + nameInput);

            log.debug("[TEST] Sent data for email should be visible and accurate");
            Assert.assertTrue(sendTextBoxPage.isSubmittedEMailVisible());
            Assert.assertEquals(sendTextBoxPage.getSubmittedEMailText(), "Email:" + emailInput);

            log.debug("[TEST] Sent data for current address should be visible and accurate");
            Assert.assertTrue(sendTextBoxPage.isSubmittedCurrentAddressVisible());
            Assert.assertEquals(sendTextBoxPage.getSubmittedCurrentAddressText(), "Current Address :" + currentAddressInput);

            log.debug("[TEST] Sent data for permanent address should be visible and accurate");
            Assert.assertTrue(sendTextBoxPage.isSubmittedPermanentAddressVisible());
            Assert.assertEquals(sendTextBoxPage.getSubmittedPermanentAddressText(), "Permananet Address :" + permanentAddressInput);
            driver.quit();
        } finally{
            driver.quit();
        }
    }
}