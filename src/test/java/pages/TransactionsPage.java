package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class TransactionsPage extends BasePage {
    public TransactionsPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//button[@ng-click='transactions()']")
    public WebElement transactionsButtonElement;
    @FindBy(xpath = "//a[contains(text(),'Date-Time')]")
    public WebElement dateTimeButton;
    @FindBy(xpath = "//button[@ng-click='reset()']")
    public WebElement resetButton;
    @FindBy(xpath = "//button[@ng-click='back()']")
    public WebElement backButton;


    public void selectTransactionsButton() {
        elementHelper.clickJSElement(transactionsButtonElement);
    }

    public void clickDateTimeButton() {
        elementHelper.clickJSElement(dateTimeButton);
    }

    public void clickResetButton() {
        elementHelper.clickJSElement(resetButton);
    }

    public void clickBackButton() {
        elementHelper.clickJSElement(backButton);
    }
}

