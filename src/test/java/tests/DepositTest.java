package tests;

import org.testng.annotations.Test;
import pages.*;
import proiect.SharedData;

public class DepositTest extends SharedData {

    public DepositTest() {
    }

    @Test
    public void depositPage() {

        HomePage homePage = new HomePage(driver);
        homePage.clickLogin();

        String userName = "Hermoine Granger";
        CustomerLoginPage customerLoginPage = new CustomerLoginPage(driver);
        customerLoginPage.selectCustomerByName(userName);

        customerLoginPage.clickLogin();
        customerLoginPage.selectAccountDropdown();

        DepositPage depositPage = new DepositPage(driver);
        depositPage.clickDepositButton();
        depositPage.fillAmountElement("100");
        depositPage.setDepositButtonElement();
        depositPage.validateDepositSuccess("Deposit Successful");

        depositPage.clickDepositButton();
        depositPage.selectAccountByName("1002");
        depositPage.fillAmountDepositPound("100");
        depositPage.clickDepositPound();
        depositPage.validatePoundDepositSuccess("Deposit Successful");

        depositPage.clickDepositButton();
        depositPage.selectAccountByName("1003");
        depositPage.fillAmountDepositRupee("100");
        depositPage.clickDepositRupee();
        depositPage.validateRupeeDepositSuccess("Deposit Successful");


    }
}
