package tests;

import org.testng.annotations.Test;
import pages.AddCustomerPage;
import pages.BankManagerLoginPage;
import pages.HomePage;
import proiect.SharedData;

public class AddCustomerTest extends SharedData {
    public AddCustomerTest() {
    }

    @Test
    public void addCustomer() {
        HomePage homePage = new HomePage(driver);
        homePage.clickBankManager();

        BankManagerLoginPage bankManagerLoginPage = new BankManagerLoginPage(driver);
        bankManagerLoginPage.clickAddCustomerPage();

        AddCustomerPage addCustomerPage = new AddCustomerPage(driver);
        String firstName = "Maria";
        addCustomerPage.setFirstName(firstName);

        String lastName = "Ionescu";
        addCustomerPage.setLastName(lastName);

        String postCode = "123456";
        addCustomerPage.setPostCode(postCode);

        addCustomerPage.addCustomerButton();
    }

}

