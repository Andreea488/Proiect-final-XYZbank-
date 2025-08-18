package tests;

import org.testng.annotations.Test;
import pages.BankManagerLoginPage;
import pages.HomePage;
import methods.SharedData;

public class BankManagerLoginTest extends SharedData {

    @Test
    public void bankManagertest() {

        HomePage homePage = new HomePage(driver);
        homePage.clickBankManager();

        BankManagerLoginPage bankManagerLoginPage = new BankManagerLoginPage(driver);
        bankManagerLoginPage.clickAddCustomerPage();

        bankManagerLoginPage.assertAddCustomerButtonExists();
        bankManagerLoginPage.assertOpenAccountButtonExists();
        bankManagerLoginPage.assertCutomersButtonExists();

        homePage.clickHome();
    }

}

