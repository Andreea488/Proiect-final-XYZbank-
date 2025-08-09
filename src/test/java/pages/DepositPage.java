package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DepositPage extends BasePage {
    public DepositPage(WebDriver driver) {
        super(driver);

    }

    @FindBy(xpath = "//button[@ng-click='deposit()']")
    public WebElement depositButtonElement;
    @FindBy(xpath = "//input[@ng-model='amount']")
    public WebElement amountToBeDeposited;
    @FindBy(xpath = "//button[text()='Deposit']")
    public WebElement clickFinalDepositButton;
    @FindBy(xpath = "//span[@ng-show='message']")
    public WebElement depositSuccessMessage;

    @FindBy(id = "accountSelect")
    public WebElement accountSelectionDropdown;
    @FindBy(xpath = "//form[@ng-submit='deposit()']//input[@ng-model='amount']")
    public WebElement amountToBeDepositedPound;
    @FindBy(xpath = "//button[text()='Deposit']")
    public WebElement clickFinalDepositPound;
    @FindBy(xpath = "//span[@ng-show='message']")
    public WebElement depositSuccessMessagePound;

    @FindBy(xpath = "//input[@ng-model='amount']")
    public WebElement amountToBeDepositedRupee;
    @FindBy(xpath = "//button[text()='Deposit']")
    public WebElement clickFinalDepositRupee;
    @FindBy(xpath = "//span[@ng-show='message']")
    public WebElement depositSuccessMessageRupee;


    public void clickDepositButton() {
        elementHelper.clickJSElement(depositButtonElement);
    }

    public void fillAmountElement(String value) {
        elementHelper.fillElement(amountToBeDeposited, value);
    }

    public void setDepositButtonElement() {
        elementHelper.clickJSElement(clickFinalDepositButton);
    }

    public void validateDepositSuccess(String expectedMessage) {
        elementHelper.validateElementEqualsText(depositSuccessMessage, expectedMessage);
    }

    public void selectAccountByName(String accountName) {
        elementHelper.selectDropDownItemByXpath(accountSelectionDropdown, ".//option[text()='" + accountName + "']", accountName);
    }

    public void fillAmountDepositPound(String value) {
        elementHelper.fillElement(amountToBeDepositedPound, value);
    }

    public void clickDepositPound() {
        elementHelper.clickJSElement(clickFinalDepositPound);
    }

    public void validatePoundDepositSuccess(String expectedMessage) {
        elementHelper.validateElementEqualsText(depositSuccessMessagePound, expectedMessage);
    }

    public void fillAmountDepositRupee(String value) {
        elementHelper.fillElement(amountToBeDepositedRupee, value);
    }

    public void clickDepositRupee() {
        elementHelper.clickJSElement(clickFinalDepositRupee);
    }

    public void validateRupeeDepositSuccess(String expectedMessage) {
        elementHelper.validateElementEqualsText(depositSuccessMessageRupee, expectedMessage);
    }


}