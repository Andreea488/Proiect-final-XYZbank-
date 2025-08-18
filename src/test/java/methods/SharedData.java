package methods;

import loggerUtility.LoggerUtility;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class SharedData {

    public WebDriver driver;

    @BeforeMethod
    public void preparedEnvironment(ITestResult result) {

        LoggerUtility.startTest(result.getMethod().getMethodName());
        driver = new ChromeDriver();

        driver.get("https://www.globalsqa.com/angularJs-protractor/BankingProject/#/login");

        driver.manage().window().maximize();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterMethod
    public void clearEnvironment(ITestResult result) {
        driver.quit();
        LoggerUtility.finishTest(result.getMethod().getMethodName());
    }

}

