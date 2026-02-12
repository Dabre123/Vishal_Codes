package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LogInPage;
import pageObjects.MyAccountPage;
import utilities.DataProviders;


public class TC03LogInDP extends BaseClass{

    @Test(dataProvider = "LogINData",dataProviderClass = DataProviders.class)

    public void verifyLoginDD(String email,String Pwd,String Exp) {
        //Home Page
        HomePage HP = new HomePage(driver);
        HP.ClickMyAccount();
        HP.ClickLogIn();

        //Login Page
        LogInPage LP = new LogInPage(driver);
        LP.setLoginEmail(email);
        LP.setLoginPw(Pwd);
        LP.ClickLogin();

        //My Account Page
        MyAccountPage MP = new MyAccountPage(driver);
        boolean AccPage = MP.isMyAccountPageDispaly();

        if(Exp.equalsIgnoreCase("Valid"))
        {
            if(AccPage==true)
            {
                MP.MyAccLogOut();
                Assert.assertTrue(true);
            }
            else
            {
                Assert.fail();
            }

            if(Exp.equalsIgnoreCase("Invalid"))
            {
              MP.MyAccLogOut();
              Assert.assertTrue(false);
            }
            else
            {
                Assert.assertTrue(true);
            }
        }
    }
}
