package tests;

import org.testng.annotations.Test;
import pages.CustomerLoginPage;
import pages.DepositPage;
import pages.HomePage;
import pages.WithdrawlPage;
import proiect.SharedData;

public class WithdrawlTest extends SharedData {
    public WithdrawlTest() {
    }

    @Test
    public void withdrawlPage() {

        HomePage homePage = new HomePage(driver);
        homePage.clickLogin();

        String userName = "Hermoine Granger";
        CustomerLoginPage customerLoginPage = new CustomerLoginPage(driver);
        customerLoginPage.selectCustomerByName(userName);

        customerLoginPage.clickLogin();
        customerLoginPage.selectAccountDropdown();

        DepositPage depositPage = new DepositPage(driver);
        depositPage.clickDepositButton();
        depositPage.selectAccountByName("1001");
        depositPage.fillAmountElement("100");
        depositPage.setDepositButtonElement();
        depositPage.validateDepositSuccess("Deposit Successful");

        depositPage.clickDepositButton();
        depositPage.selectAccountByName("1002");
        depositPage.fillAmountElement("100");
        depositPage.setDepositButtonElement();
        depositPage.validateDepositSuccess("Deposit Successful");

        depositPage.clickDepositButton();
        depositPage.selectAccountByName("1003");
        depositPage.fillAmountElement("100");
        depositPage.setDepositButtonElement();
        depositPage.validateDepositSuccess("Deposit Successful");

        WithdrawlPage withdrawlPage = new WithdrawlPage(driver);
        withdrawlPage.withdrawlButton();
        withdrawlPage.selectAccountByName("1001");
        withdrawlPage.fillWithdrownElement("50");
        withdrawlPage.setClickFinalWithdrawButton();
        withdrawlPage.validateWithdrawnSuccessMessage();

        withdrawlPage.selectAccountByName("1002");
        withdrawlPage.fillWithdrownElement("50");
        withdrawlPage.setClickFinalWithdrawButton();
        withdrawlPage.validateWithdrawnSuccessMessage();

        withdrawlPage.selectAccountByName("1003");
        withdrawlPage.fillWithdrownElement("50");
        withdrawlPage.setClickFinalWithdrawButton();
        withdrawlPage.validateWithdrawnSuccessMessage();


    }
}
