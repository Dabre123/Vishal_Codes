package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage{

    public AccountRegistrationPage(WebDriver driver)
    {
        super(driver);

    }

    @FindBy(xpath = "//input[@id='input-firstname']")
    WebElement txtFirstName;
    @FindBy(xpath = "//input[@id='input-lastname']")
    WebElement txtLastName;
    @FindBy(xpath = "//input[@id='input-email']")
    WebElement txtEmailId;
    @FindBy(xpath="//input[@id='input-telephone']")
    WebElement txtTelephoe;
    @FindBy(xpath="//input[@id='input-password']")
    WebElement txtRegPW;
    @FindBy(xpath="//input[@id='input-confirm']")
    WebElement txtRegConfirmPW;
    @FindBy(xpath="//label[normalize-space()='Yes']//input[@name='newsletter']")
    WebElement AccRegNewsLetterYES;
    @FindBy(xpath="//input[@value='0']")
    WebElement AccRegNewsLetterNO;
    @FindBy(xpath="//input[@name='agree']")
    WebElement ChkAgreement;
    @FindBy(xpath="//input[@value='Continue']")
    WebElement btnContinew;
    @FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
    WebElement confirmationMsg;


    public void setFirstName(String Name)
{
    txtFirstName.sendKeys(Name);
}
    public void setLastName(String LastName)
    {
        txtLastName.sendKeys(LastName);
    }
    public void settxtEmailId(String EmailId)
    {
        txtEmailId.sendKeys(EmailId);
    }
    public void setTxtTelephoe(String Tel)
    {
        txtTelephoe.sendKeys(Tel);
    }

    public void setTxtRegPW(String PW)
    {
        txtRegPW.sendKeys(PW);
    }

    public void setTxtRegConfirmPW(String PW)
    {
        txtRegConfirmPW.sendKeys(PW);
    }

    public void setPrivacyPolicy()
    {
        ChkAgreement.click();
    }

    public void ClickCountinew()
    {
        btnContinew.click();
    }

    public String getConMsg()
    {
        try
        {
            return (confirmationMsg.getText());
        }
        catch(Exception e)
        {
            return (e.getMessage());
        }

    }




}
















