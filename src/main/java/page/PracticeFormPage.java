package page;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class PracticeFormPage extends BasePage {
    public PracticeFormPage(WebDriver driver){
        super(driver);
    }

    public enum Gender{
        MALE,
        FEMALE,
        OTHER
    }

    @FindBy(xpath = "//h5[text() = 'Forms']")
    private WebElement formsPageLink;

    @FindBy(xpath = "//div[text() = 'Forms']")
    private WebElement formsTab;

    @FindBy(xpath = "//span[text() = 'Practice Form']")
    private WebElement practiceFormTab;

    @FindBy(className = "text-center")
    private WebElement header;

    @FindBy(id = "firstName")
    private WebElement firstNameInput;

    @FindBy(id = "lastName")
    private WebElement lastNameInput;

    @FindBy(id = "userEmail")
    private WebElement userEmailInput;

    @FindBy(css = "label[for='gender-radio-1']")
    private WebElement genderRadioButtonMale;

    @FindBy(css = "label[for='gender-radio-2']")
    private WebElement genderRadioButtonFemale;

    @FindBy(css = "label[for='gender-radio-3']")
    private WebElement genderRadioButtonOther;

    @FindBy(id = "userNumber")
    private WebElement userNumberInput;

    @FindBy(className = "react-datepicker-wrapper")
    private WebElement calendarInput;

    @FindBy(className = "react-datepicker__year-select")
    private WebElement yearInputDropdown;

    @FindBy(className = "react-datepicker__month-select")
    private WebElement monthInputDropdown;

    @FindBy(className = "react-datepicker__day--028")
    private WebElement dayInput;

    @FindBy(id = "subjectsInput")
    private WebElement subjectsInput;

    @FindBy(css = "label[for='hobbies-checkbox-1']")
    private WebElement hobbiesSports;

    @FindBy(css = "label[for='hobbies-checkbox-2']")
    private WebElement hobbiesReading;

    @FindBy(css = "label[for='hobbies-checkbox-3']")
    private WebElement hobbiesMusic;

    @FindBy(id = "uploadPicture")
    private WebElement uploadFile;

    @FindBy(id = "currentAddress")
    private WebElement currentAddressInput;

    @FindBy(id = "state")
    private WebElement stateDropdown;

    @FindBy(xpath = "//div[text() = 'NCR']")
    private WebElement stateDropdownNCR;

    @FindBy(id = "city")
    private WebElement cityDropdown;

    @FindBy(xpath = "//div[text() = 'Delhi']")
    private WebElement cityDropdownDelhi;

    @FindBy(id = "submit")
    private WebElement submitButton;

    @FindBy(id = "closeLargeModal")
    private WebElement closeButton;

    // ------------Verification attributes------------
    @FindBy(xpath = "//td[text() = 'Ime Prezime']")
    private WebElement submittedName;

    @FindBy(xpath = "//td[text() = 'nadimak@primer.com']")
    private WebElement submittedEmail;

    @FindBy(xpath = "//td[text() = 'Gender']/following-sibling::td")
    private WebElement submittedGender;

    @FindBy(xpath = "//td[text() = '0601234567']")
    private WebElement submittedMobile;

    @FindBy(xpath = "//td[text() = '20 May,1960']")
    private WebElement submittedDate;

    @FindBy(xpath = "//td[text() = 'Computer Science, Maths, History, English']")
    private WebElement submittedSubjects;

    @FindBy(xpath = "//td[text() = 'Sports, Reading, Music']")
    private WebElement submittedHobbies;

    @FindBy(xpath = "//td[text() = 'testFile.png']")
    private WebElement submittedPicture;

    @FindBy(xpath = "//td[text() = 'Trenutna adresa BB']")
    private WebElement submittedAddress;

    @FindBy(xpath = "//td[text() = 'NCR Delhi']")
    private WebElement submittedStateAndCity;

    // GETTERS --------------------------------
    public WebElement getFormsPageLink(){
        return formsPageLink;
    }

    public WebElement getPracticeFormTab(){
        return practiceFormTab;
    }

    public WebElement getGenderRadioButtonMale(){
        return genderRadioButtonMale;
    }

    public WebElement getGenderRadioButtonFemale(){
        return genderRadioButtonFemale;
    }

    public WebElement getGenderRadioButtonOther(){
        return genderRadioButtonOther;
    }

    public WebElement getSubjectsInput(){
        return subjectsInput;
    }

    public WebElement getHobbiesSports(){ return hobbiesSports; }

    public WebElement getCloseButton(){ return closeButton; }

    // ------------------------------------------------

    /* Scroll to the certain element on the page */
    public void moveToElement(WebElement element){
        scrollIntoView(element);
    }

    /* When in home page, click on the Forms Page section */
    public void clickFormsSection(){
        formsPageLink.click();
    }

    /* When in Forms page, click on the Forms section */
    public void clickFormsTab(){
        formsTab.click();
    }

    /* Check is Practice Form tab visible in the Forms section */
    public boolean isPracticeFormVisible(){
        return practiceFormTab.isDisplayed();
    }

    /* Click on the Text Box tab */
    public void clickPracticeForm(){
        practiceFormTab.click();
    }

    /* Step of verification to check is Text Box tab is clicked in previous step */
    public boolean isHeaderVisible(){
        return header.isDisplayed();
    }

    /* Enter first name credentials in form */
    public void enterFirstName(String firstName){
        firstNameInput.sendKeys(firstName);
    }

    /* Enter last name credentials in form */
    public void enterLastName(String lastName){
        lastNameInput.sendKeys(lastName);
    }

    /* Enter email address credentials in form */
    public void enterEmail(String email){
        userEmailInput.sendKeys(email);
    }

    /* Click on the Radio Button gender */
    public void clickGenderRadioButton(WebElement genderRadioButton){
        genderRadioButton.click();
    }

    /* Enter mobile number credentials in form */
    public void enterUserNumber(String mobileNumber){
        userNumberInput.sendKeys(mobileNumber);
    }

    /* Setting a certain date on the calendar from the String parameter */
    public void enterCertainDateOnCalendar(String date){
        calendarInput.click();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d/M/yyyy");
        LocalDate parsedDate = LocalDate.parse(date, formatter);

        String year = String.valueOf(parsedDate.getYear());
        String month = String.valueOf(parsedDate.getMonthValue());
        String day = String.valueOf(parsedDate.getDayOfMonth());

        Select selectDate = new Select(yearInputDropdown);
        selectDate.selectByVisibleText(year);

        int mesec = Integer.parseInt(month);
        mesec -= 1;
        month = Integer.toString(mesec);

        selectDate = new Select(monthInputDropdown);
        selectDate.selectByValue(month);

        String dayClass = (day.length() == 1)
                ? "react-datepicker__day--00" + day
                : "react-datepicker__day--0" + day;

        WebElement dayElement = driver.findElement(By.className(dayClass));
        dayElement.click();
    }

    /* Setting a certain date on the calendar */
    public void enterCertainDateOnCalendar() {
        calendarInput.click();

        Select selectDate = new Select(yearInputDropdown);
        selectDate.selectByVisibleText("1999");

        selectDate = new Select(monthInputDropdown);
        selectDate.selectByValue("4");

        dayInput.click();
    }

    /* Setting a random date on the calendar */
    public void enterRandomDateOnCalendar(){
        calendarInput.click();

        Select selectDateYear = new Select(yearInputDropdown);
        int randomGeneratedYear = ThreadLocalRandom.current().nextInt(1900, 2101);
        selectDateYear.selectByValue(Integer.toString(randomGeneratedYear));

        Select selectDateMonth = new Select(monthInputDropdown);
        int randomGeneratedMonth = ThreadLocalRandom.current().nextInt(0, 12);
        selectDateMonth.selectByValue(Integer.toString(randomGeneratedMonth));

        String day = "react-datepicker__day--0";
        Set<Integer> monthsWith31 = new HashSet<>(Arrays.asList(0, 2, 4, 6, 7, 9, 11));
        Set<Integer> monthsWith30 = new HashSet<>(Arrays.asList(3, 5, 8, 10));
        int randomGeneratedDay;

        if(monthsWith31.contains(randomGeneratedMonth))
            randomGeneratedDay = ThreadLocalRandom.current().nextInt(1, 32);
        else if(monthsWith30.contains(randomGeneratedMonth))
            randomGeneratedDay = ThreadLocalRandom.current().nextInt(1, 31);
        else if(randomGeneratedYear % 4 == 0)
            randomGeneratedDay = ThreadLocalRandom.current().nextInt(1, 30);
        else
            randomGeneratedDay = ThreadLocalRandom.current().nextInt(1, 29);

        day += Integer.toString(randomGeneratedDay);

        dayInput.click();
        //clickRandomDay();
    }

    /* Enters subjects from the initialized array in the autocomplete field with drop-down menu */
    public void enterSubjects(String[] subjects){
        subjectsInput.click();

        for(String subject : subjects){
            subjectsInput.sendKeys(subject);
            subjectsInput.sendKeys(Keys.ENTER);
        }
    }

    /* Select hobbies from the checkbox */
    public void clickOnAllCheckbox(){
        hobbiesSports.click();
        hobbiesReading.click();
        hobbiesMusic.click();
    }

    /* Uploads a file from the Disk with the specified path */
    public void clickOnUploadFile(String filePath){
        uploadFile.sendKeys(filePath);
    }

    /* Enter address value from the variable */
    public void enterCurrentAddress(String currentAddress){
        currentAddressInput.sendKeys(currentAddress);
    }

    /* Clicks on the certain state and the city from dropdown menu */
    public void clickOnStateAndCity(){
        stateDropdown.click();
        stateDropdownNCR.click();

        cityDropdown.click();
        cityDropdownDelhi.click();
    }

    /* Clicks on the submit button and sends form */
    public void clickOnSubmitButton(){
        submitButton.click();
    }

    // GETTERS FOR SUBMITTED VALUES --------------------------------
    public String getSubmittedName(){ return submittedName.getText(); }
    public String getSubmittedEmail(){ return submittedEmail.getText(); }
    public String getSubmittedGender(){ return submittedGender.getText(); }
    public String getSubmittedMobile(){ return submittedMobile.getText(); }
    public String getSubmittedDate(){ return submittedDate.getText(); }
    public String getSubmittedSubjects(){ return submittedSubjects.getText(); }
    public boolean isHobbiesSportsSelected(){
        WebElement hobbiesSportsTextBox = driver.findElement(By.id("hobbies-checkbox-1"));
        return hobbiesSportsTextBox.isSelected();
    }
    public boolean isHobbiesReadingSelected(){
        WebElement hobbiesReadingTextBox = driver.findElement(By.id("hobbies-checkbox-2"));
        return hobbiesReadingTextBox.isSelected();
    }
    public boolean isHobbiesMusicSelected(){
        WebElement hobbiesMusicTextBox = driver.findElement(By.id("hobbies-checkbox-3"));
        return hobbiesMusicTextBox.isSelected();
    }
    public String getSubmittedHobbies(){ return submittedHobbies.getText(); }
    public String getSubmittedPicture(){ return submittedPicture.getText(); }
    public String getSubmittedAddress(){ return submittedAddress.getText(); }
    public String getSubmittedStateAndCity(){ return submittedStateAndCity.getText(); }

    /* Close submitted form */
    public void closeSubmittedForm(){
        closeButton.click();
    }

}