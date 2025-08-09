package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OpenAccountPage extends BasePage {

    public OpenAccountPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//select[@id='userSelect']")
    public WebElement customerNameDropdown;
    @FindBy(xpath = "//select[@id='currency']")
    public WebElement currencyDropdown;
    @FindBy(xpath = "//button[text()='Process']")
    public WebElement processButton;

    public void selectCustomerNameDropdown(String customerName) {
        elementHelper.selectDropDownItemByXpath(customerNameDropdown, ".//option[text()='" + customerName + "']", customerName);
    }

    public void selectCurrencyDropdown(String currency) {
        elementHelper.selectDropDownItemByXpath(currencyDropdown, ".//option[text()='" + currency + "']", currency);
    }

    public void selectProcessButton() {
        elementHelper.clickJSElement(processButton);
    }

    public void verifyAlertText(String alert) {
        elementHelper.verifyAlertContainsText(alert);
        elementHelper.closeAlert();
    }
}
