package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CustomerLoginPage extends BasePage {

    public WebDriver driver;

    public CustomerLoginPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(id = "userSelect")
    public WebElement userSelectionDropdown;
    @FindBy(xpath = "//button[@class='btn btn-default']")
    public WebElement loginButtonElement;
    @FindBy(xpath = "//select[@ng-options='account for account in Accounts']")
    public WebElement accountDropdown;
    @FindBy(xpath = "//button[@class='btn logout']")
    public WebElement logoutButtonElement;
    @FindBy(id = "accountSelect")
    public WebElement globalAccountDropdown;

    public void selectCustomerByName(String name) {
        elementHelper.selectDropDownItemByXpath(userSelectionDropdown, ".//option[text()='" + name + "']", name);
    }

    public void clickLogin() {
        elementHelper.clickElement(loginButtonElement);
    }

    public void selectAccountDropdown() {
        elementHelper.clickJSElement(accountDropdown);
    }

    public void clickLogoutButton() {
        elementHelper.clickJSElement(logoutButtonElement);
    }

    public void selectAccountByName(String accountNumber) {
        elementHelper.selectDropDownItemByXpath(globalAccountDropdown, ".//option[text()='" + accountNumber + "']", accountNumber);

    }
}


