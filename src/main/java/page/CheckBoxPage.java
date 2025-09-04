package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckBoxPage extends BasePage{
    public CheckBoxPage(WebDriver driver){
        super(driver);
    }

    @FindBy(xpath = "//h5[text() = 'Elements']")
    private WebElement elementsPageLink;

    @FindBy(xpath = "div[text() = 'Elements']")
    private WebElement elementsTab;

    @FindBy(id = "item-1")
    private WebElement checkBoxElement;

    @FindBy(className = "text-center")
    private WebElement header;

    @FindBy(className = "rct-checkbox")
    private WebElement checkBoxButton;

    @FindBy(id = "result")
    private WebElement checkBoxResultDiv;

    // GETTERS
    public WebElement getElementsPageLink(){
        return elementsPageLink;
    }

    public WebElement getCheckBoxButton(){
        return checkBoxButton;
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

    /* Check is Check Box visible in the Elements section*/
    public boolean isCheckBoxVisible(){
        return checkBoxElement.isDisplayed();
    }

    /* Click on the CheckBox tab */
    public void clickCheckBox(){
        checkBoxElement.click();
    }

    /* Step of verification to check is Text Box tab is clicked in previous step */
    public boolean isHeaderVisible(){
        return header.isDisplayed();
    }

    public void clickOnCheckBoxButton(){
        checkBoxButton.click();
    }

    public boolean isCheckBoxResultDivVisible(){
        return checkBoxResultDiv.isDisplayed();
    }

}