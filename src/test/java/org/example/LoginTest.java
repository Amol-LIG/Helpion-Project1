package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;

public class LoginTest {




//
//   WebDriver driver = new ChromeDriver();
//
    ////   public  WebDriver driver ;
    ////   public WebDriverWait wait;
//   // ExtentReports extent;
//  // ExtentTest test;
//

    protected WebDriver driver;

    @BeforeMethod
    public void setup() {

        // Create ChromeOptions
        ChromeOptions options = new ChromeOptions();
        // Disable notification popups
        options.addArguments("--disable-notifications");

        driver = new ChromeDriver(options);


        driver.manage().window().maximize();
        driver.get("https://lelab-hstg.helpion.com");
    }

//    void launchBrowser() {
//        WebDriverManager.chromedriver().setup();
//
////
////       System.out.println("Chrome binary: " + System.getProperty("webdriver.chrome.driver"));
////
////
////        // Set Chrome options for headless mode
////        ChromeOptions options = new ChromeOptions();
////       options.addArguments("--headless");
////       options.addArguments("--disable-gpu"); // Disable GPU hardware acceleration
////        options.addArguments("--disable-dev-shm-usage"); // Overcome limited resource problems
////        options.addArguments("--no-sandbox"); // Bypass OS security model
////
////
////
////        // Initialize driver with Chrome options
////        driver = new ChromeDriver(options);
////
//
//
//        driver.manage().window().maximize();
//        driver.get("https://leader-fms.discretal.com/login/");
//
//
//    }
//
//
//    @BeforeMethod
//    public void setup() {
    ////
    ////        ExtentSparkReporter sparkReporter = new ExtentSparkReporter("extentReport.html");
    ////        extent = new ExtentReports();
    ////        extent.attachReporter(sparkReporter);
    ////
    ////        test = extent.createTest("LoginTest", "Verifying login functionality");
//        launchBrowser();
//    }

    @Test
    public void LoginTest() throws IOException, InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("Helpion");
        loginPage.enterPassword("Helpion@24#");

        loginPage.clickLogin();
        // extent.flush();
    }

    @Test
    public void InvalidLoginTest() throws IOException, InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("g.amol@leadergroup.com");
        loginPage.enterPassword("Leader@123");

        loginPage.clickLogin();
        // extent.flush();
    }

    @Test
    public void ClickOnRemembermeTest() throws IOException, InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickontheremeberme();

        // extent.flush();
    }


    @Test
    public void ClickOnHelpdeskTest() throws IOException, InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        Thread.sleep(1000);

        WebElement hiddenElement = driver.findElement(By.cssSelector("body > div > div > div > div.text-center.text-muted.mt-3 > a"));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", hiddenElement);

        // extent.flush();
    }


    @Test
    public void LogOutTest() throws IOException, InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("Helpion");
        loginPage.enterPassword("Helpion@24#");
        loginPage.clickLogin();
        Thread.sleep(3000);
        loginPage.clickontheHH();
        Thread.sleep(2000);
        loginPage.clickontheLogout();
        // extent.flush();
    }


    @Test
    public void ClickOnProfileTest() throws IOException, InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("Helpion");
        loginPage.enterPassword("Helpion@24#");
        loginPage.clickLogin();
        Thread.sleep(3000);
        loginPage.clickontheHH();
        Thread.sleep(2000);
        loginPage.clickontheProfile();
        // extent.flush();
    }
    @Test
    public void ChangeProfileTest() throws IOException, InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("Helpion");
        loginPage.enterPassword("Helpion@24#");
        loginPage.clickLogin();
        Thread.sleep(3000);
        loginPage.clickontheHH();
        Thread.sleep(2000);
        loginPage.clickontheProfile();
        Thread.sleep(1000);
        // loginPage.clickChangeontheProfile();
        loginPage.clickontheProfile();
        loginPage.clickontheHH();

        // extent.flush();
    }
    @Test
    public void ChangeTheDefaultProfileTest() throws IOException, InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("Helpion");
        loginPage.enterPassword("Helpion@24#");
        loginPage.clickLogin();
        Thread.sleep(3000);
        loginPage.clickontheHH();
        Thread.sleep(1000);
        loginPage.ClickOnMySetting();
        Thread.sleep(3000);
        loginPage.ClickOnDeafaultProfile();
        Thread.sleep(2000);
        loginPage.SelectTheDeafaultProfile();
        Thread.sleep(1000);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
        Thread.sleep(1000);

        loginPage.ClickOnTheSave();
    }


    @Test
    public void SeeTheCompanyNameTest() throws IOException, InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("Helpion");
        loginPage.enterPassword("Helpion@24#");
        loginPage.clickLogin();
        Thread.sleep(3000);
        loginPage.clickontheHH();
    }
    @Test
    public void SelectTheEntityTest() throws IOException, InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("Helpion");
        loginPage.enterPassword("Helpion@24#");
        loginPage.clickLogin();
        Thread.sleep(3000);
        loginPage.clickontheHH();
        Thread.sleep(2000);
        loginPage.clickOnTheCompanyName();
        Thread.sleep(2000);
        loginPage.SelectTheEntity();
        Thread.sleep(2000);
        loginPage.clickOnTheCompanyName();
        // extent.flush();
    }
    @Test
    public void SearchTheEntityTest() throws IOException, InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("Helpion");
        loginPage.enterPassword("Helpion@24#");
        loginPage.clickLogin();
        Thread.sleep(3000);
        loginPage.clickontheHH();
        Thread.sleep(2000);
        loginPage.clickOnTheCompanyName();
        Thread.sleep(3000);
        loginPage.SearchTheEntity("Leader Group");

        // extent.flush();
    }
    @Test
    public void ClearSearchTheEntityTest() throws IOException, InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("Helpion");
        loginPage.enterPassword("Helpion@24#");
        loginPage.clickLogin();
        Thread.sleep(3000);
        loginPage.clickontheHH();
        Thread.sleep(2000);
        loginPage.clickOnTheCompanyName();
        Thread.sleep(3000);
        loginPage.SearchTheEntity("Leader Group");
        Thread.sleep(2000);
        loginPage.ClearTheEntity();
        // extent.flush();
    }
    @Test
    public void SelectAllTheEntityTest() throws IOException, InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("Helpion");
        loginPage.enterPassword("Helpion@24#");
        loginPage.clickLogin();
        Thread.sleep(3000);
        loginPage.clickontheHH();
        Thread.sleep(2000);
        loginPage.clickOnTheCompanyName();
        Thread.sleep(3000);
        loginPage.SelectAllTheEntity();

        // extent.flush();)
    }

//    @Test
//    public void ChangeLanguageTest() throws IOException, InterruptedException {
//        LoginPage loginPage = new LoginPage(driver);
//        loginPage.enterUsername("Helpion");
//        loginPage.enterPassword("Helpion@24#");
//        loginPage.clickLogin();
//        Thread.sleep(3000);
//        loginPage.clickontheHH();
//        Thread.sleep(1000);
//loginPage.ClickOnTheChangeLanguage();
//        Thread.sleep(1000);
//        loginPage.SelectTheLanguage();
//        Thread.sleep(1000);
//        loginPage.ClickOnTheChangeLanguage();
//    }

    @Test
    public void SearchTheLanguageTest() throws IOException, InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("Helpion");
        loginPage.enterPassword("Helpion@24#");
        loginPage.clickLogin();
        Thread.sleep(3000);
        loginPage.clickontheHH();
        Thread.sleep(1000);
        loginPage.ClickOnTheChangeLanguage();
        Thread.sleep(1000);
        loginPage.SearchTheLanguage("Eesti");
    }


    @Test
    public void ClickOnMySettingsTest() throws IOException, InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("Helpion");
        loginPage.enterPassword("Helpion@24#");
        loginPage.clickLogin();
        Thread.sleep(3000);
        loginPage.clickontheHH();
        Thread.sleep(1000);
        loginPage.ClickOnMySetting();
    }

    @Test
    public void UpdateSurnameandFirstnameTest() throws IOException, InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("Helpion");
        loginPage.enterPassword("Helpion@24#");
        loginPage.clickLogin();
        Thread.sleep(3000);
        loginPage.clickontheHH();
        Thread.sleep(1000);
        loginPage.ClickOnMySetting();
        Thread.sleep(1000);
        loginPage.ClickOnTheSurname();
        Thread.sleep(1000);
        loginPage.EnterTheSurname("Helpion");
        Thread.sleep(1000);
        // loginPage.ClickOnTheSave();
    }

    @Test
    public void UpdateTheLanguageTest() throws IOException, InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("Helpion");
        loginPage.enterPassword("Helpion@24#");
        loginPage.clickLogin();
        Thread.sleep(3000);
        loginPage.clickontheHH();
        Thread.sleep(1000);
        loginPage.ClickOnMySetting();
        Thread.sleep(2000);
        loginPage.ClickOnTheUpdateLanguage();
        Thread.sleep(1000);
        loginPage.SelectTheUpdateLanguage();
        Thread.sleep(1000);
        // loginPage.ClickOnTheSave();

    }

    @Test
    public void UpdateThePasswordTest() throws IOException, InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("Helpion");
        loginPage.enterPassword("Helpion@24#");
        loginPage.clickLogin();
        Thread.sleep(3000);
        loginPage.clickontheHH();
        Thread.sleep(1000);
        loginPage.ClickOnMySetting();
        Thread.sleep(2000);
        loginPage.ClickOnTheUpdatePassword("Helpion@24#");
        Thread.sleep(1000);
        loginPage.ClickOnTheConfirmPassword("Helpion@24#");
        // loginPage.ClickOnTheSave();

    }

    @Test
    public void UpdateThePhoneNumberTest() throws IOException, InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("Helpion");
        loginPage.enterPassword("Helpion@24#");
        loginPage.clickLogin();
        Thread.sleep(3000);
        loginPage.clickontheHH();
        Thread.sleep(1000);
        loginPage.ClickOnMySetting();
        Thread.sleep(2000);
        loginPage.UpdateThePhoneNumber("9975801148");
        // loginPage.ClickOnTheSave();

    }

    @Test
    public void UpdateTheEmployeeIDTest() throws IOException, InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("Helpion");
        loginPage.enterPassword("Helpion@24#");
        loginPage.clickLogin();
        Thread.sleep(3000);
        loginPage.clickontheHH();
        Thread.sleep(1000);
        loginPage.ClickOnMySetting();
        Thread.sleep(2000);
        loginPage.UpdateTheEmployeeID("LIGI0276");
        // loginPage.ClickOnTheSave();

    }
    @Test
    public void UpdateTheTimeZoneTest() throws IOException, InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("Helpion");
        loginPage.enterPassword("Helpion@24#");
        loginPage.clickLogin();
        Thread.sleep(3000);
        loginPage.clickontheHH();
        Thread.sleep(1000);
        loginPage.ClickOnMySetting();
        Thread.sleep(2000);
        loginPage.ClickOnTheUpdateTimeZone();
        Thread.sleep(1000);
        loginPage.SelectTheTimeZone();

        // loginPage.ClickOnTheSave();

    }

    @Test
    public void UpdateTheEmailTest() throws IOException, InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("Helpion");
        loginPage.enterPassword("Helpion@24#");
        loginPage.clickLogin();
        Thread.sleep(3000);
        loginPage.clickontheHH();
        Thread.sleep(1000);
        loginPage.ClickOnMySetting();
        Thread.sleep(2000);
        loginPage.CClickOnTheUpdateEmail();
        Thread.sleep(2000);
        loginPage.EnterTheUpdateEmail("assist@leadergroup.com");
        // loginPage.ClickOnTheSave();
    }


    @Test
    public void SelectTheLocationTest() throws IOException, InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("Helpion");
        loginPage.enterPassword("Helpion@24#");
        loginPage.clickLogin();
        Thread.sleep(3000);
        loginPage.clickontheHH();
        Thread.sleep(1000);
        loginPage.ClickOnMySetting();
        Thread.sleep(2000);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,800)");
        Thread.sleep(2000);
        loginPage.ClickOnTheSelectLocation();
        Thread.sleep(2000);
        loginPage.UpdateTheSelectLocation();
        // loginPage.ClickOnTheSave();
    }
    @Test
    public void ClickOnThePersonlizationTest() throws IOException, InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("Helpion");
        loginPage.enterPassword("Helpion@24#");
        loginPage.clickLogin();
        Thread.sleep(3000);
        loginPage.clickontheHH();
        Thread.sleep(1000);
        loginPage.ClickOnMySetting();
        Thread.sleep(2000);
        loginPage.ClickOnThePersonlization();
    }
    @Test
    public void ChangeDisplayFirstNameandLastNameTest() throws IOException, InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("Helpion");
        loginPage.enterPassword("Helpion@24#");
        loginPage.clickLogin();
        Thread.sleep(3000);
        loginPage.clickontheHH();
        Thread.sleep(1000);
        loginPage.ClickOnMySetting();
        Thread.sleep(2000);
        loginPage.ClickOnThePersonlization();
        Thread.sleep(3000);
        loginPage.ClickOnTheDisplayFirstnameandLastname();
        Thread.sleep(1000);
        loginPage.SelectTheDisplayFirstnameandLastname();
        // loginPage.ClickOnTheSave();

    }
    @Test
    public void ChangeDisplayDateFormatTest() throws IOException, InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("Helpion");
        loginPage.enterPassword("Helpion@24#");
        loginPage.clickLogin();
        Thread.sleep(3000);
        loginPage.clickontheHH();
        Thread.sleep(1000);
        loginPage.ClickOnMySetting();
        Thread.sleep(2000);
        loginPage.ClickOnThePersonlization();
        Thread.sleep(3000);
        loginPage.ClickOnTheDisplayDateFormat();
        Thread.sleep(1000);
        loginPage.SelectTheDateFormat();
        // loginPage.ClickOnTheSave();

    }
    @Test
    public void ChangeNumberFormatTest() throws IOException, InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("Helpion");
        loginPage.enterPassword("Helpion@24#");
        loginPage.clickLogin();
        Thread.sleep(3000);
        loginPage.clickontheHH();
        Thread.sleep(1000);
        loginPage.ClickOnMySetting();
        Thread.sleep(2000);
        loginPage.ClickOnThePersonlization();
        Thread.sleep(3000);
        loginPage.ClickTheDisplayNumberFormat();
        Thread.sleep(1000);
        loginPage.SelectTheNumerFormat();

        // loginPage.ClickOnTheSave();

    }
    @Test
    public void ChangeResultDisplayFormatTest() throws IOException, InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("Helpion");
        loginPage.enterPassword("Helpion@24#");
        loginPage.clickLogin();
        Thread.sleep(3000);
        loginPage.clickontheHH();
        Thread.sleep(1000);
        loginPage.ClickOnMySetting();
        Thread.sleep(2000);
        loginPage.ClickOnThePersonlization();
        Thread.sleep(3000);
        loginPage.ClickOnTheResultDisplayFormat();
        Thread.sleep(1000);
        loginPage.SelectTheResultFormat();
        // loginPage.ClickOnTheSave();

    }
    @Test
    public void ChangeTheDisplayCounterTest() throws IOException, InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("Helpion");
        loginPage.enterPassword("Helpion@24#");
        loginPage.clickLogin();
        Thread.sleep(3000);
        loginPage.clickontheHH();
        Thread.sleep(1000);
        loginPage.ClickOnMySetting();
        Thread.sleep(2000);
        loginPage.ClickOnThePersonlization();
        Thread.sleep(3000);
        loginPage.ClickOnTheDisplayCounter();
        Thread.sleep(1000);
        loginPage.SelectTheCounter();
        // loginPage.ClickOnTheSave();

    }
    @Test
    public void ChangeTheNotificationFormatTest() throws IOException, InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("Helpion");
        loginPage.enterPassword("Helpion@24#");
        loginPage.clickLogin();
        Thread.sleep(3000);
        loginPage.clickontheHH();
        Thread.sleep(1000);
        loginPage.ClickOnMySetting();
        Thread.sleep(2000);
        loginPage.ClickOnThePersonlization();
        Thread.sleep(3000);
        loginPage.ClickOnTheChangeNotificationFormat();
        Thread.sleep(1000);
        loginPage.SelectTheNotificationFormat();
        // loginPage.ClickOnTheSave();

    }
    @Test
    public void ChangeThePDFExportFormatTest() throws IOException, InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("Helpion");
        loginPage.enterPassword("Helpion@24#");
        loginPage.clickLogin();
        Thread.sleep(3000);
        loginPage.clickontheHH();
        Thread.sleep(1000);
        loginPage.ClickOnMySetting();
        Thread.sleep(2000);
        loginPage.ClickOnThePersonlization();
        Thread.sleep(3000);
        loginPage.ClickOnThePDFExportFormat();
        Thread.sleep(1000);
        loginPage.SelectThePDFExportFormat();
        // loginPage.ClickOnTheSave();
    }
    @Test
    public void ChangeThePalatteFormatTest() throws IOException, InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("Helpion");
        loginPage.enterPassword("Helpion@24#");
        loginPage.clickLogin();
        Thread.sleep(3000);
        loginPage.clickontheHH();
        Thread.sleep(1000);
        loginPage.ClickOnMySetting();
        Thread.sleep(2000);
        loginPage.ClickOnThePersonlization();
        Thread.sleep(3000);
        loginPage.ClickOnThePalatteFormat();
        Thread.sleep(1000);
        loginPage.SelectThePalatteFormat();
        // loginPage.ClickOnTheSave();
    }
    @Test
    public void ChangeThePageLayoutFormatTest() throws IOException, InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("Helpion");
        loginPage.enterPassword("Helpion@24#");
        loginPage.clickLogin();
        Thread.sleep(3000);
        loginPage.clickontheHH();
        Thread.sleep(1000);
        loginPage.ClickOnMySetting();
        Thread.sleep(2000);
        loginPage.ClickOnThePersonlization();
        Thread.sleep(3000);
        loginPage.ClickOnThePageLayoutFormat();
        Thread.sleep(1000);
        loginPage.SelectThePageLayoutFormat();
        // loginPage.ClickOnTheSave();
    }
    @Test
    public void ChangeTheTimelineDateDisplayTest() throws IOException, InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("Helpion");
        loginPage.enterPassword("Helpion@24#");
        loginPage.clickLogin();
        Thread.sleep(3000);
        loginPage.clickontheHH();
        Thread.sleep(1000);
        loginPage.ClickOnMySetting();
        Thread.sleep(2000);
        loginPage.ClickOnThePersonlization();
        Thread.sleep(5000);

        // Scroll down the page
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
        Thread.sleep(1000);
        // Optional: Add a wait if needed
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }


        Thread.sleep(500);
        loginPage.ClickonTheChangeTimelineDateDisplayFormat();
        Thread.sleep(1000);
        loginPage.SelectTheChangeTimelineDateDisplayFormat();

//        // loginPage.ClickOnTheSave();
    }

    @Test
    public void ChangeTheCreatedItemAfterCreationTest() throws IOException, InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("Helpion");
        loginPage.enterPassword("Helpion@24#");
        loginPage.clickLogin();
        Thread.sleep(3000);
        loginPage.clickontheHH();
        Thread.sleep(1000);
        loginPage.ClickOnMySetting();
        Thread.sleep(2000);
        loginPage.ClickOnThePersonlization();
        Thread.sleep(3000);
        loginPage.ClickOnTheCreatedItemAfterCreation();
        Thread.sleep(1000);
        loginPage.SelectTheCreatedItemAfterCreation();
//        // loginPage.ClickOnTheSave();
    }
    @Test
    public void ChangeTheDefaultAssetsTest() throws IOException, InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("Helpion");
        loginPage.enterPassword("Helpion@24#");
        loginPage.clickLogin();
        Thread.sleep(3000);
        loginPage.clickontheHH();
        Thread.sleep(1000);
        loginPage.ClickOnMySetting();
        Thread.sleep(2000);
        loginPage.ClickOnThePersonlization();
        Thread.sleep(5000);

        // Scroll down the page
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
        Thread.sleep(1000);
        // Optional: Add a wait if needed
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        loginPage.ClickonTheDeafultAsset();
        Thread.sleep(1000);
        loginPage.SelectTheDeafultAsset();
        //        // loginPage.ClickOnTheSave();

    }


    @AfterMethod
    public void teardown() {
        driver.quit();
    }









































}
