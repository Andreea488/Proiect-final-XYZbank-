package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class WithdrawlPage extends BasePage {
    public WithdrawlPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//button[@ng-click='withdrawl()']")
    public WebElement clickWithdrawlButton;
    @FindBy(xpath = "//form[@ng-submit='withdrawl()']//input[@ng-model='amount']")
    public WebElement amountToBeWithdrawn;
    @FindBy(xpath = "//button[text()='Withdraw']")
    public WebElement clickFinalWithdrawButton;
    @FindBy(xpath = "//span[text()='Transaction successful']")
    public WebElement withdrawnSuccessMessage;
    @FindBy(id = "accountSelect")
    public WebElement accountSelectionDropdown;

    public void withdrawlButton() {
        elementHelper.clickJSElement(clickWithdrawlButton);
    }

    public void fillWithdrownElement(String value) {
        elementHelper.fillElement(amountToBeWithdrawn, value);
    }

    public void setClickFinalWithdrawButton() {
        elementHelper.clickJSElement(clickFinalWithdrawButton);
    }

    public void validateWithdrawnSuccessMessage() {
        elementHelper.validateElementEqualsText(withdrawnSuccessMessage, "Transaction successful");
    }

    public void selectAccountByName(String accountName) {
        elementHelper.selectDropDownItemByXpath(accountSelectionDropdown, ".//option[text()='" + accountName + "']", accountName);

    }
}