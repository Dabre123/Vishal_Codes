package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class LogInPage extends BasePage{
    public LogInPage(WebDriver driver)
    {
        super(driver);
    }

    @FindBy(xpath = "//input[@id='input-email']")
    WebElement txtLogInEmail;
    @FindBy(xpath = "//input[@id='input-password']")
    WebElement txtPW;
    @FindBy(xpath = "//input[@value='Login']")
    WebElement btnLogin;

    public void setLoginEmail(String email)
    {
        txtLogInEmail.sendKeys(email);
    }
    public void setLoginPw(String PW)
    {
        txtPW.sendKeys(PW);
    }
    public void ClickLogin()
    {
        btnLogin.click();
    }

}
