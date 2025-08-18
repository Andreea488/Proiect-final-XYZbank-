package tests;

import org.testng.annotations.Test;
import pages.BankManagerLoginPage;
import pages.CustomersPage;
import pages.HomePage;
import methods.SharedData;

public class CustomersTest extends SharedData {

    @Test
    public void customersPage() {

        HomePage homePage = new HomePage(driver);
        homePage.clickBankManager();

        BankManagerLoginPage bankManagerLoginPage = new BankManagerLoginPage(driver);
        bankManagerLoginPage.clickCustomersPage();

        CustomersPage customersPage = new CustomersPage(driver);
        String customersName = "Neville";
        customersPage.findCustomer(customersName);
        customersPage.deleteCustomer(customersName);

        homePage.clickHome();
    }
}

