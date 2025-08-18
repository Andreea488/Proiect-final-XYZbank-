package tests;

import org.testng.annotations.Test;
import pages.*;
import methods.SharedData;

public class OpenAccountTest extends SharedData {
    @Test
    public void openAccountPage() {

        HomePage homePage = new HomePage(driver);
        homePage.clickBankManager();

        BankManagerLoginPage bankManagerLoginPage = new BankManagerLoginPage(driver);
        bankManagerLoginPage.clickOpenAccountPage();

        OpenAccountPage openAccountPage = new OpenAccountPage(driver);
        String customerName = "Hermoine Granger";
        openAccountPage.selectCustomerNameDropdown(customerName);

        openAccountPage.selectCurrencyDropdown("Dollar");
        openAccountPage.selectProcessButton();
        openAccountPage.verifyAlertText("Account created successfully with account Number :1016");

        homePage.clickHome();
    }
}
