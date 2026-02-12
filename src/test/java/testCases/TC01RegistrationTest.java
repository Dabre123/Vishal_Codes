package testCases;

import net.bytebuddy.utility.RandomString;
import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;

import java.time.Duration;

public class TC01RegistrationTest extends BaseClass {


    @Test(groups = "Sanity")
    public void TestRegistration()

    {
        try {

            logger.info("****Test TC01RegistrationTest Started *** ");
            HomePage HP = new HomePage(driver);
            HP.ClickMyAccount();
            HP.ClickRegister();

            logger.info("Enter Records/Data");
            AccountRegistrationPage AccReg = new AccountRegistrationPage(driver);

            AccReg.setFirstName(randomeString().toUpperCase());
            AccReg.setLastName(randomeString().toUpperCase());
            AccReg.settxtEmailId(randomeString() + "@gmail.com");

            AccReg.setTxtTelephoe(randomeString());
            String StrPW = randomeString();
            AccReg.setTxtRegPW(StrPW);
            AccReg.setTxtRegConfirmPW(StrPW);
            AccReg.setPrivacyPolicy();
            AccReg.ClickCountinew();

            logger.info("Validation");
            String ValMsg = AccReg.getConMsg();

            Assert.assertEquals(ValMsg, "Your Account Has Been Created!");
        }
        catch (Exception e)
        {
            logger.error("Test Fail");
            logger.debug("Debug Log");
            Assert.fail();
        }

        logger.info("****Finish*******");
    }



}

