package methods;

import loggerUtility.LoggerUtility;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class ElementHelper {

    public WebDriver driver;

    public ElementHelper(WebDriver driver) {
        this.driver = driver;
    }

    public void selectDropDownItemByXpath(WebElement element, String xpath, String expectedText) {
        waitVisibleElement(element);
        WebElement dropDownItemElement = element.findElement(By.xpath(xpath));
        clickElement(dropDownItemElement);
        String elementText = dropDownItemElement.getText();
        Assert.assertEquals(elementText, expectedText, "Actual element text: " + elementText + " is different than " + expectedText);
    }

    public void clickJSElement(WebElement element) {
        waitVisibleElement(element);
        JavascriptExecutor executor = (JavascriptExecutor) driver;
        executor.executeScript("arguments[0].click();", element);
    }

    public void clickJSElementByXpath(String path) {
        JavascriptExecutor executor = (JavascriptExecutor) driver;
        WebElement element = driver.findElement(By.xpath(path));
        executor.executeScript("arguments[0].click();", element);
    }

    public void clickElement(WebElement element) {
        waitVisibleElement(element);
        LoggerUtility.info("The user clicks on " + describeElement(element));
        element.click();
    }

    public void verifyAlertContainsText(String text) {
        String alertText = driver.switchTo().alert().getText();
        Assert.assertTrue(alertText.contains(text), "Alerta " + alertText + ", nu contine textul " + text);
    }

    public void closeAlert() {
        driver.switchTo().alert().accept();
    }

    public void fillElement(WebElement element, String value) {
        waitVisibleElement(element);
        LoggerUtility.info("The user types value '" + value + "' into " + describeElement(element));
        element.sendKeys(value);
    }

    public void validateElementContainsText(WebElement element, String expectedText) {
        waitVisibleElement(element);
        Assert.assertTrue(element.getText().contains(expectedText), "Actual element text: " + element.getText() + " is different than " + expectedText);
    }

    public void validateElementEqualsText(WebElement element, String expectedText) {
        waitVisibleElement(element);
        String elementText = element.getText();
        LoggerUtility.info("Validate that " + describeElement(element) +
                " has text '" + expectedText + "'");
        Assert.assertEquals(element.getText(), expectedText, "Actual element text: " + elementText + " is different than " + expectedText);
    }

    public void waitVisibleElement(WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        LoggerUtility.info("Waiting for element to be visible and clickable : " + describeElement(element));
        wait.until(ExpectedConditions.visibilityOf(element));
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    private String describeElement(WebElement element) {
        if (element == null) {
            return "an unidentified element (null)";
        }

        String text = element.getText();
        if (text != null && !text.trim().isEmpty()) {
            return "element with text '" + text.trim() + "'";
        }

        String name = element.getAttribute("name");
        if (name != null && !name.isEmpty()) {
            return "element with name '" + name + "'";
        }

        String id = element.getAttribute("id");
        if (id != null && !id.isEmpty()) {
            return "element with id '" + id + "'";
        }

        return "an unidentified element";
    }
}




