package test;

import java.lang.invoke.MethodHandles;
import java.nio.file.Paths;
import java.text.DateFormatSymbols;
import java.time.Duration;
import java.util.concurrent.ThreadLocalRandom;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;
import page.PracticeFormPage;

public class PracticeFormTest extends BaseTest {
    private static final Logger log = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    String convertMonth(int monthNumber){
        return new DateFormatSymbols().getMonths()[monthNumber-1];
    }

    @Test(groups = {"smoke"})
    public void testPracticeForm(){
        try {
            String firstNameInput = "Ime";
            String lastNameInput = "Prezime";
            String emailInput = "nadimak@primer.com";
            String genderInput = "";
            String mobileNumberInput = "0601234567";
            String dateInput = "20/05/1960";
            String[] subjectsInput = {"Computer Science", "Maths", "History", "English"};
            String filePath = Paths.get("src", "test", "resources", "files", "testFile.png").toAbsolutePath().toString();
            String currentAddressInput = "Trenutna adresa BB";

            PracticeFormPage sendPracticeFormPage = new PracticeFormPage(driver);

            log.debug("[TEST] Navigate to page 'https://demoqa.com/'");
            driver.get("https://demoqa.com");

            log.debug("[TEST] Move to the given element");
            sendPracticeFormPage.moveToElement(sendPracticeFormPage.getFormsPageLink());

            log.debug("[TEST] Click on 'Forms' section and verify you are navigated to the Forms page");
            sendPracticeFormPage.clickFormsSection();
            Assert.assertEquals(driver.getCurrentUrl(), "https://demoqa.com/forms");

            log.debug("[TEST] Click on Forms tab and verify Practice Form appeared");
            if (!sendPracticeFormPage.isPracticeFormVisible()) {
                sendPracticeFormPage.clickFormsTab();
            }

            log.debug("[TEST] Click on 'Practice Form' tab and verify you are navigated to practice form page");
            sendPracticeFormPage.clickPracticeForm();
            Assert.assertEquals(driver.getCurrentUrl(), "https://demoqa.com/automation-practice-form");

            log.debug("[TEST] Additional visual verification");
            Assert.assertTrue(sendPracticeFormPage.isHeaderVisible());

            log.debug("[TEST] Move to the given element");
            sendPracticeFormPage.moveToElement(sendPracticeFormPage.getGenderRadioButtonMale());
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
            wait.until(ExpectedConditions.visibilityOf(sendPracticeFormPage.getGenderRadioButtonMale()));

            log.debug("[TEST] Sending keys for first name, last name and email");
            sendPracticeFormPage.enterFirstName(firstNameInput);
            sendPracticeFormPage.enterLastName(lastNameInput);
            sendPracticeFormPage.enterEmail(emailInput);

            /* Choosing a random gender in radio button form */
            PracticeFormPage.Gender[] genders = PracticeFormPage.Gender.values();
            PracticeFormPage.Gender randomGeneratedGender = genders[ThreadLocalRandom.current().nextInt(genders.length)];

            log.debug("[TEST] Clicking on one gender radio button");
            // Clicking on random generated gender
            switch (randomGeneratedGender) {
                case MALE:
                    sendPracticeFormPage.clickGenderRadioButton(sendPracticeFormPage.getGenderRadioButtonMale());
                    genderInput = "Male";
                    break;
                case FEMALE:
                    sendPracticeFormPage.clickGenderRadioButton(sendPracticeFormPage.getGenderRadioButtonFemale());
                    genderInput = "Female";
                    break;
                case OTHER:
                    sendPracticeFormPage.clickGenderRadioButton(sendPracticeFormPage.getGenderRadioButtonOther());
                    genderInput = "Other";
                    break;
                default:
                    System.err.println("Error occurred - wrong value for gender caught");
                    System.exit(1);
            }

            log.debug("[TEST] Sending phone number keys");
            sendPracticeFormPage.enterUserNumber(mobileNumberInput);

            log.debug("[TEST] Move to the given element");
            sendPracticeFormPage.moveToElement(sendPracticeFormPage.getHobbiesSports());

            log.debug("[TEST] Setting a certain date on the calendar from the String parameter");
            sendPracticeFormPage.enterCertainDateOnCalendar(dateInput);

/*
    log.debug("Setting a certain date on the calendar");
    sendPracticeFormPage.enterCertainDateOnCalendar();
*/

/*  log.debug("Setting a random date on the calendar");
    sendPracticeFormPage.enterRandomDateOnCalendar();
*/
            sendPracticeFormPage.moveToElement(sendPracticeFormPage.getHobbiesSports());
            wait.until(ExpectedConditions.visibilityOf(sendPracticeFormPage.getHobbiesSports()));

            log.debug("[TEST] Sending subjects from the initialized array");
            sendPracticeFormPage.enterSubjects(subjectsInput);

            log.debug("[TEST] Clicking on all hobbies checkboxes");
            sendPracticeFormPage.clickOnAllCheckbox();

            log.debug("[TEST] CLicking on Choose file button");
            sendPracticeFormPage.clickOnUploadFile(filePath);

            log.debug("[TEST] Sending current address");
            sendPracticeFormPage.enterCurrentAddress(currentAddressInput);

            log.debug("[TEST] Clicking on the state");
            sendPracticeFormPage.clickOnStateAndCity();

            log.debug("[TEST] Click on the submit button");
            sendPracticeFormPage.clickOnSubmitButton();

            log.debug("[TEST] Verify is sent name equal to the displayed one");
            Assert.assertEquals(sendPracticeFormPage.getSubmittedName(), firstNameInput + " " + lastNameInput);

            log.debug("[TEST] Verify is sent email equal to the displayed one");
            Assert.assertEquals(sendPracticeFormPage.getSubmittedEmail(), emailInput);

            log.debug("[TEST] Verify is sent gender equal to the displayed one");
            Assert.assertEquals(sendPracticeFormPage.getSubmittedGender(), genderInput);

            log.debug("[TEST] Verify is sent mobile equal to the displayed one");
            Assert.assertEquals(sendPracticeFormPage.getSubmittedMobile(), mobileNumberInput);

            log.debug("[TEST] Verify is sent date of birth equal to the displayed one");
            String[] dates = dateInput.split("/");
            int monthNumber = Integer.parseInt(dates[1]);
            String monthName = convertMonth(monthNumber);
            String date = dates[0] + " " + monthName + "," + dates[2];
            Assert.assertEquals(sendPracticeFormPage.getSubmittedDate(), date);

            log.debug("[TEST] Verify is sent subjects equal to the displayed one");
            String subjects = "";
            int i = 0;
            for (String subject : subjectsInput) {
                i++;
                subjects = subjects.concat(subject);

                if (i < subjectsInput.length)
                    subjects = subjects.concat(", ");
            }
            Assert.assertEquals(sendPracticeFormPage.getSubmittedSubjects(), subjects);

            log.debug("[TEST] Verify is sent hobbies equal to the displayed one");
            String hobbies = "";
            if (sendPracticeFormPage.isHobbiesSportsSelected())
                hobbies = hobbies.concat("Sports, ");
            if (sendPracticeFormPage.isHobbiesReadingSelected())
                hobbies = hobbies.concat("Reading, ");
            if (sendPracticeFormPage.isHobbiesMusicSelected())
                hobbies = hobbies.concat("Music");
            Assert.assertEquals(sendPracticeFormPage.getSubmittedHobbies(), hobbies);

            log.debug("[TEST] Verify is sent picture equal to the displayed one");
            String[] path = filePath.split("\\\\");
            String fileName = path[path.length - 1];
            Assert.assertEquals(sendPracticeFormPage.getSubmittedPicture(), "testFile.png");

            log.debug("[TEST] Verify is sent address equal to the displayed one");
            Assert.assertEquals(sendPracticeFormPage.getSubmittedAddress(), currentAddressInput);

            // log.debug("Move to the given element");
            // sendPracticeFormPage.moveToElement(sendPracticeFormPage.getCloseButton());

            // sendPracticeFormPage.closeSubmittedForm();
            driver.quit();
        } finally {
            driver.quit();
        }
    }
}