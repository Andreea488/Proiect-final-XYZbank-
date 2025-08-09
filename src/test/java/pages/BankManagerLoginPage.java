package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class BankManagerLoginPage extends BasePage {

    public BankManagerLoginPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//button[contains(text(),'Add Customer')]")
    public WebElement addCustomerPage;
    @FindBy(xpath = "//button[contains(text(),'Open Account')]")
    public WebElement openAccountPage;
    @FindBy(xpath = "//button[contains(text(),'Customers')]")
    public WebElement customersPage;

    public void assertAddCustomerButtonExists() {
        elementHelper.validateElementContainsText(addCustomerPage, "Add Customer");
    }

    public void assertOpenAccountButtonExists() {
        elementHelper.validateElementContainsText(openAccountPage, "Open Account");
    }

    public void assertCutomersButtonExists() {
        elementHelper.validateElementContainsText(customersPage, "Customers");
    }

    public void clickAddCustomerPage() {
        elementHelper.clickElement(addCustomerPage);
    }

    public void clickOpenAccountPage() {
        elementHelper.clickElement(openAccountPage);
    }

    public void clickCustomersPage() {
        elementHelper.clickElement(customersPage);
    }

}