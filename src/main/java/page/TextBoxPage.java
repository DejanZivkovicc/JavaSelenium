package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class TextBoxPage extends BasePage {

    public TextBoxPage(WebDriver driver){
        super(driver);
    }

    @FindBy(xpath = "//h5[text() = 'Elements']")
    private WebElement elementsPageLink;

    @FindBy(xpath = "div[text() = 'Elements']")
    private WebElement elementsTab;

    @FindBy(id = "item-0")
    private WebElement textBoxElement;

    @FindBy(className = "text-center")
    private WebElement header;

    @FindBy(id = "userName")
    private WebElement usernameInput;

    @FindBy(id = "userEmail")
    private WebElement emailInput;

    @FindBy(id = "currentAddress")
    private WebElement currentAddressInput;

    @FindBy(id = "permanentAddress")
    private WebElement permanentAddressInput;

    @FindBy(id = "submit")
    private WebElement submitButton;

    @FindBy(id = "output")
    private WebElement submittedDivBox;

    @FindBy(id = "name")
    private WebElement submittedName;

    @FindBy(id = "email")
    private WebElement submittedEMail;

    @FindBy(css = "p[id = 'currentAddress']")
    private WebElement submittedCurrentAddress;

    @FindBy(css = "p[id= 'permanentAddress']")
    private WebElement submittedPermanentAddress;


    // GETTERS
    public WebElement getElementsPageLink(){
        return elementsPageLink;
    }

    public WebElement getCurrentAddressInput(){
        return currentAddressInput;
    }

    public String getSubmittedNameText(){
        return submittedName.getText();
    }

    public String getSubmittedEMailText(){
        return submittedEMail.getText();
    }

    public String getSubmittedCurrentAddressText(){
        return submittedCurrentAddress.getText();
    }

    public String getSubmittedPermanentAddressText(){
        return submittedPermanentAddress.getText();
    }

    public WebElement getSubmitButton(){
        return submitButton;
    }

    // ------------------------------------------------

    /* Scroll to the certain element on the page */
    public void moveToElement(WebElement element){
        scrollIntoView(element);
    }

    /* When in home page, click on the Elements Page section */
    public void clickElementsSection(){
        elementsPageLink.click();
    }

    /* When in Elements page, click on the Elements section */
    public void clickElementsTab(){
        elementsTab.click();
    }

    /* Check is Text Box tab visible in the Elements section */
    public boolean isTextBoxVisible(){
        return textBoxElement.isDisplayed();
    }

    /* Click on the Text Box tab */
    public void clickTextBox(){
        textBoxElement.click();
    }

    /* Step of verification to check is Text Box tab is clicked in previous step */
    public boolean isHeaderVisible(){
        return header.isDisplayed();
    }

    /* Enter username credentials in form */
    public void enterFullName(String name){
        usernameInput.sendKeys(name);
    }

    /* Enter email credentials in form */
    public void enterEmail(String email){
        emailInput.sendKeys(email);
    }

    /* Enter current address credentials in form */
    public void enterCurrentAddress(String address){
        currentAddressInput.sendKeys(address);
    }

    /* Enter permanent address credentials in form */
    public void enterPermanentAddress(String address){
        permanentAddressInput.sendKeys(address);
    }

    /* Click on the submit button after we're done with entering credentials */
    public void clickSubmit(){
        submitButton.click();
    }

    /* Verification step to see was submit button clicked */
    public boolean isSubmittedDivBoxVisible(){
        return submittedDivBox.isDisplayed();
    }

    /* Checking if expected credentials match with the actual ones */
    public boolean isSubmittedNameVisible(){
        return submittedName.isDisplayed();
    }

    /* Checking if expected credentials match with the actual ones */
    public boolean isSubmittedEMailVisible(){ return submittedEMail.isDisplayed(); }

    /* Checking if expected credentials match with the actual ones */
    public boolean isSubmittedCurrentAddressVisible(){
        return submittedCurrentAddress.isDisplayed();
    }

    /* Checking if expected credentials match with the actual ones */
    public boolean isSubmittedPermanentAddressVisible(){
        return submittedPermanentAddress.isDisplayed();
    }
}