package testCases;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.Parameters;


public class BaseClass {
    public WebDriver driver;
    public Logger logger;
    public Properties P;

    @BeforeClass
    @Parameters({"os","browser"})
    public void setup(String os,String br) throws IOException {
        //Loading config file
        FileReader File =new FileReader("./src//test//resources//config.properties");
        P=new Properties();
        P.load(File);

        logger=LogManager.getLogger(this.getClass());

        switch (br.toLowerCase())
        {
            case  "chrome" : driver=new ChromeDriver();break;
            case  "edge" :   driver=new EdgeDriver();break;
            case  "firefox" :driver=new FirefoxDriver();break;
            default:
                System.out.println("Invalid Browser Name "); return;
        }

        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        driver.get(P.getProperty("AppUrl"));
        driver.manage().window().maximize();
    }

    @AfterClass
    public void tearDown()
    {
        driver.close();
    }


    public String randomeString()
    {
        String generatedString=RandomStringUtils.randomAlphabetic(5);
        return generatedString;
    }

    public String randomeNumber()
    {
        String generatedString=RandomStringUtils.randomNumeric(10);
        return generatedString;
    }

    public String randomAlphaNumeric()
    {
        String str=RandomStringUtils.randomAlphabetic(3);
        String num=RandomStringUtils.randomNumeric(3);

        return (str+"@"+num);
    }

    public String captureScreen(String name) {

        return name;
    }}
