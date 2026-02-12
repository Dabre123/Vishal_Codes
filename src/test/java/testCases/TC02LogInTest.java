package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LogInPage;
import pageObjects.MyAccountPage;

import java.util.logging.Logger;

public class TC02LogInTest extends BaseClass {

    @Test(groups = {"Sanity","Regression"})
    public void LoginTest()

    {
       try {
           logger.info("*****Test Start**********");

           //Home Page
           HomePage HP = new HomePage(driver);
           HP.ClickMyAccount();
           HP.ClickLogIn();

           //Login Page
           logger.debug("**Debug Log***");
           LogInPage LP = new LogInPage(driver);
           LP.setLoginEmail(P.getProperty("EmailId"));
           LP.setLoginPw(P.getProperty("PW"));
           LP.ClickLogin();

           //My Account Page
           MyAccountPage MP = new MyAccountPage(driver);
           boolean AccPage = MP.isMyAccountPageDispaly();

           //Validation
           Assert.assertTrue(AccPage);

           //Log Out
           MP.MyAccLogOut();

           logger.info("********Test Finished*******");
       }
        catch(Exception e)
        {
            Assert.fail();
        }




    }
}
