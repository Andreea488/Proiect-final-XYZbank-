package tests;

import org.testng.annotations.Test;
import pages.CustomerLoginPage;
import pages.HomePage;
import pages.TransactionsPage;
import proiect.SharedData;

public class TransactionsTest extends SharedData {
    public TransactionsTest() {
    }

    @Test
    public void transactionsPage() {

        HomePage homePage = new HomePage(driver);
        homePage.clickLogin();

        String userName = "Hermoine Granger";

        CustomerLoginPage customerLoginPage = new CustomerLoginPage(driver);
        customerLoginPage.selectCustomerByName(userName);
        customerLoginPage.clickLogin();
        customerLoginPage.selectAccountDropdown();

        TransactionsPage transactionsPage = new TransactionsPage(driver);
        transactionsPage.selectTransactionsButton();

        transactionsPage.clickDateTimeButton();
        transactionsPage.clickResetButton();
        transactionsPage.clickBackButton();

    }
}