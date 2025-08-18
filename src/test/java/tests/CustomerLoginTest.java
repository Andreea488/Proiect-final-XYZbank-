package tests;

import org.testng.annotations.Test;
import pages.CustomerLoginPage;
import pages.HomePage;
import methods.SharedData;

public class CustomerLoginTest extends SharedData {

    @Test
    public void testMethod() {

        HomePage homePage = new HomePage(driver);
        homePage.clickLogin();

        String userName = "Hermoine Granger";

        CustomerLoginPage customerLoginPage = new CustomerLoginPage(driver);
        customerLoginPage.selectCustomerByName(userName);
        customerLoginPage.clickLogin();
        customerLoginPage.selectAccountDropdown();
        customerLoginPage.selectAccountByName("1001");

        customerLoginPage.clickLogoutButton();


    }

}

