package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//button[text()='Home']")
    public WebElement homeButton;
    @FindBy(xpath = "//button[text()='Customer Login']")
    public WebElement customerLoginButton;
    @FindBy(xpath = "//button[text()='Bank Manager Login']")
    public WebElement bankManagerLoginButton;

    public void clickHome() {
        elementHelper.clickElement(homeButton);
    }

    public void clickLogin() {
        elementHelper.clickElement(customerLoginButton);
    }

    public void clickBankManager() {
        elementHelper.clickJSElement(bankManagerLoginButton);
    }
}