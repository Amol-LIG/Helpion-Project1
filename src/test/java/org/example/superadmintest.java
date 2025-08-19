package org.example;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;

public class superadmintest {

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
    public void ChangeTheDefaultProfileTest() throws IOException, InterruptedException {
        superadmin superadmin=new superadmin(driver);
        superadmin.enterUsername("Helpion");
        superadmin.enterPassword("Helpion@24#");
        superadmin.clickLogin();
        Thread.sleep(3000);
        superadmin.clickontheHH();
        Thread.sleep(1000);
        superadmin.ClickOnMySetting();
        Thread.sleep(3000);
        superadmin.ClickOnDeafaultProfile();
        Thread.sleep(2000);
        superadmin.SelectTheDeafaultProfile();
        Thread.sleep(1000);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
        Thread.sleep(1000);
        superadmin.ClickOnTheSave();
    }














}
