package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddCustomerPage extends BasePage {

    public AddCustomerPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//input[@ng-model='fName']")
    public WebElement firstNameElement;
    @FindBy(xpath = "//input[@ng-model='lName']")
    public WebElement lastNameElement;
    @FindBy(xpath = "//input[@ng-model='postCd']")
    public WebElement postCodeElement;
    @FindBy(xpath = "//button[@type='submit' and contains(text(),'Add Customer')]")
    public WebElement addCustomerButton;

    public void setFirstName(String firstName) {
        elementHelper.fillElement(firstNameElement, firstName);
    }

    public void setLastName(String lastName) {
        elementHelper.fillElement(lastNameElement, lastName);
    }

    public void setPostCode(String postCode) {
        elementHelper.fillElement(postCodeElement, postCode);
    }

    public void addCustomerButton() {
        elementHelper.clickJSElement(addCustomerButton);
    }

}