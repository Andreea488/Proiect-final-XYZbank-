package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import methods.ElementHelper;

public class BasePage {

    public WebDriver driver;
    public ElementHelper elementHelper;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        elementHelper = new ElementHelper(driver);

        PageFactory.initElements(driver, this);
    }
}
