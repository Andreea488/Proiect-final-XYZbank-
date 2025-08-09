package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CustomersPage extends BasePage {
    public CustomersPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//input[@placeholder='Search Customer']")
    public WebElement searchCustomerElement;
    @FindBy(xpath = "(//button[@ng-click='deleteCust(cust)'])[1]")
    public WebElement deleteCustomerButton;

    public void findCustomer(String customerName) {
        elementHelper.fillElement(searchCustomerElement, customerName);
    }

    public void deleteCustomer(String customerName) {
        String xpath = "//td[text()='" + customerName + "']/following-sibling::td/button[@ng-click='deleteCust(cust)']";
        elementHelper.clickJSElementByXpath(xpath);

    }
}
