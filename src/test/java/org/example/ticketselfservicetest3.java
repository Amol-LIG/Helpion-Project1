package org.example;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;

public class ticketselfservicetest3 {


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
    public void ClickOnClosedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheClosedTicket();
    }
    @Test
    public void SeeTheClosedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheClosedTicket();
        Thread.sleep(1000);
//        ticketselfservice3.ClickOnTheBlankInClosedTicket();
//        Thread.sleep(1000);
        ticketselfservice3.SeeTheClosedTicket();
    }
    @Test
    public void SeeTTheClosedTicketDetailsTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheClosedTicket();
        Thread.sleep(1000);
//        ticketselfservice3.ClickOnTheBlankInClosedTicket();
//        Thread.sleep(1000);
        ticketselfservice3.SeeTheClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.SeeTheTicketDetailInClosedTicket();
    }
    @Test
    public void SeeTheActorsInClosedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheClosedTicket();
        Thread.sleep(1000);
//        ticketselfservice3.ClickOnTheBlankInClosedTicket();
//        Thread.sleep(1000);
        ticketselfservice3.SeeTheClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.SeeTheActorsInClosedTicket();
    }
    @Test
    public void SeeTheBlankInClosedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheBlankInClosedTicket();
    }

    @Test
    public void SeeTheServiceLevelsInClosedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheClosedTicket();
        Thread.sleep(1000);
//        ticketselfservice3.ClickOnTheBlankInClosedTicket();
//        Thread.sleep(1000);
        ticketselfservice3.SeeTheClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.SeeTheServiceLevelsInClosedTicket();
    }
    @Test
    public void SeeTheLinkedTicketInClosedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheClosedTicket();
        Thread.sleep(1000);
//        ticketselfservice3.ClickOnTheBlankInClosedTicket();
//        Thread.sleep(1000);
        ticketselfservice3.SeeTheClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.SeeTheLinkedTicketInClosedTicket();
    }

    @Test
    public void SelectTheTimeLineFilterInClosedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheClosedTicket();
        Thread.sleep(1000);
//        ticketselfservice3.ClickOnTheBlankInClosedTicket();
//        Thread.sleep(1000);
        ticketselfservice3.SeeTheClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTimeLineFilterinClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.SelectTheTimeLineFilterinClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.SelectTheTimeLineFilterinClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTimeLineFilterinClosedTicket();
    }
    @Test
    public void SeeTheStatisticsInClosedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheClosedTicket();
        Thread.sleep(1000);
//        ticketselfservice3.ClickOnTheBlankInClosedTicket();
//        Thread.sleep(1000);
        ticketselfservice3.SeeTheClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheStatisticsInClosedTicket();
    }
    @Test
    public void SeeTheApprovalInClosedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheClosedTicket();
        Thread.sleep(1000);
//        ticketselfservice3.ClickOnTheBlankInClosedTicket();
//        Thread.sleep(1000);
        ticketselfservice3.SeeTheClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheApprovalInClosedTicket();
    }
    @Test
    public void SeeTheKnowledgeBaseInClosedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheClosedTicket();
        Thread.sleep(1000);
//        ticketselfservice3.ClickOnTheBlankInClosedTicket();
//        Thread.sleep(1000);
        ticketselfservice3.SeeTheClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheKnowledgeBaseInClosedTicket();
    }
    @Test
    public void SeeTheItemsInClosedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheClosedTicket();
        Thread.sleep(1000);
//        ticketselfservice3.ClickOnTheBlankInClosedTicket();
//        Thread.sleep(1000);
        ticketselfservice3.SeeTheClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheItemInClosedTicket();
    }
    @Test
    public void SeeTheAllInClosedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheClosedTicket();
        Thread.sleep(1000);
//        ticketselfservice3.ClickOnTheBlankInClosedTicket();
//        Thread.sleep(1000);
        ticketselfservice3.SeeTheClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheAllInClosedTicket();
    }
    @Test
    public void SearchTheNewTicketInClosedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheClosedTicket();
        Thread.sleep(1000);
//        ticketselfservice2.ClickOnTheBlankInSolvedTicket();
//        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheSearchNewTicketinClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheSelectTheSearchNewTicketInClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.SelectTheeSearchNewTicketInClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.AgainClickOnTheSearchNewTicketInClosedTicket();
    }
    @Test
    public void SeeTheTicketListInClosedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheBlankInClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheListInClosedTicket();
        Thread.sleep(2000);
        ticketselfservice3.ClickOnClosePanelInClosedTicket();
    }
    @Test
    public void AddTheRuleInClosedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnAddRuleInClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheRuleStatusInClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.SelectRuleStatusInClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.AgainClickOnTheSearchNewTicketInClosedTicket();
    }
    @Test
    public void DeleteTheRuleInClosedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnAddRuleInClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheRuleStatusInClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.SelectRuleStatusInClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.AgainClickOnTheSearchNewTicketInClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.DeleteTheRuleInClosedTicket();
    }
    @Test
    public void AddTheGlobalRuleInClosedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.AddTheGlobalTheRuleInClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickTheGlobalTheRuleStatusInClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.SelectTheGlobalTheRuleStatusInClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.AgainClickOnTheSearchNewTicketInClosedTicket();
        Thread.sleep(1000);

    }
    @Test
    public void DeleteTheGlobalRuleInClosedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.AddTheGlobalTheRuleInClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickTheGlobalTheRuleStatusInClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.SelectTheGlobalTheRuleStatusInClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.AgainClickOnTheSearchNewTicketInClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.DeleteTheGlobalTheRuleInClosedTicket();
    }
    @Test
    public void AddTheGroupInClosedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.AddTheGroupInClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheGroupStatusInClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.SelectTheGroupStatusInClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.AgainClickOnTheSearchNewTicketInClosedTicket();
    }
    @Test
    public void DeleteTheGroupInClosedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.AddTheGroupInClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheGroupStatusInClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.SelectTheGroupStatusInClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.AgainClickOnTheSearchNewTicketInClosedTicket();
        Thread.sleep(2000);
        ticketselfservice3.DeleteTheGroupInClosedTicket();
    }
    @Test
    public void SaveCurrentSearchInClosedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheSaveCurrentSearchInClosedTicket();
        Thread.sleep(2000);
        ticketselfservice3.EnterTheNameOfSaveCurrentSearchInClosedTicket("Test8");
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheAddSaveCurrentSearchInClosedTicket();

    }
    @Test
    public void SeeTheShowAsMapInClosedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheShowAsMapInClosedTicket();
        Thread.sleep(2000);
        ticketselfservice3.ClickOnTheShowAsMapInClosedTicket();
    }
    @Test
    public void SeeTheShowTrasbinInClosedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheTrasBinInClosedTicket();
        Thread.sleep(1000);

    }
    @Test
    public void SeeTheShowToggleSearchInClosedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheShowToggleSearchInClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheShowToggleSearchInClosedTicket();
    }
    @Test
    public void ChangeTheRowandPageInClosedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheRowandPageInClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.SelectTheRowandPageInClosedTicket();
    }
    @Test
    public void ClickOnDeletedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheDeletedTicket();
    }
    @Test
    public void SeeTheDeletedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheDeletedTicket();
        Thread.sleep(1000);
//        ticketselfservice3.ClickOnTheBlankInClosedTicket();
//        Thread.sleep(1000);
        ticketselfservice3.SeeTheDeletedTicket();
    }
    @Test
    public void SeeTTheDeletedTicketDetailsTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheDeletedTicket();
        Thread.sleep(1000);
//        ticketselfservice3.ClickOnTheBlankInClosedTicket();
//        Thread.sleep(1000);
        ticketselfservice3.SeeTheDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.SeeTheTicketDetailInDeletedTicket();
    }
    @Test
    public void SeeTheActorsInDeletedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheDeletedTicket();
        Thread.sleep(1000);
//        ticketselfservice3.ClickOnTheBlankInClosedTicket();
//        Thread.sleep(1000);
        ticketselfservice3.SeeTheDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.SeeTheActorsInDeletedTicket();
    }
    @Test
    public void SeeTheServiceLevelsInDeletedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheDeletedTicket();
        Thread.sleep(1000);
//        ticketselfservice3.ClickOnTheBlankInClosedTicket();
//        Thread.sleep(1000);
        ticketselfservice3.SeeTheDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.SeeTheServiceLevelsInDeletedTicket();
    }
    @Test
    public void SeeTheLinkedTicketInDeletedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheDeletedTicket();
        Thread.sleep(1000);
//        ticketselfservice3.ClickOnTheBlankInClosedTicket();
//        Thread.sleep(1000);
        ticketselfservice3.SeeTheDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.SeeTheLinkedTicketInDeletedTicket();
    }

    @Test
    public void SelectTheTimeLineFilterInDeletedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheDeletedTicket();
        Thread.sleep(1000);
//        ticketselfservice3.ClickOnTheBlankInClosedTicket();
//        Thread.sleep(1000);
        ticketselfservice3.SeeTheDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTimeLineFilterinDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.SelectTheTimeLineFilterinDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.SelectTheTimeLineFilterinDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTimeLineFilterinDeletedTicket();
    }
    @Test
    public void AnswerTheTicketInSolvedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheDeletedTicket();
        Thread.sleep(1000);
//        ticketselfservice3.ClickOnTheBlankInClosedTicket();
//        Thread.sleep(1000);
        ticketselfservice3.SeeTheDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickAnswerInClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickAnswerDescriptionofClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.SelectNumberDescriptionOfAnswerInClosedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickAddOfAnswerinClosedTicket();
    }
    @Test
    public void SeeTheStatisticsInDeletedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheDeletedTicket();
        Thread.sleep(1000);
//        ticketselfservice3.ClickOnTheBlankInClosedTicket();
//        Thread.sleep(1000);
        ticketselfservice3.SeeTheDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheStatisticsInDeletedTicket();
    }
    @Test
    public void SeeTheApprovalInDeletedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheDeletedTicket();
        Thread.sleep(1000);
//        ticketselfservice3.ClickOnTheBlankInClosedTicket();
//        Thread.sleep(1000);
        ticketselfservice3.SeeTheDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheApprovalInDeletedTicket();
    }
    @Test
    public void SeeTheKnowledgeBaseInDeletedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheDeletedTicket();
        Thread.sleep(1000);
//        ticketselfservice3.ClickOnTheBlankInClosedTicket();
//        Thread.sleep(1000);
        ticketselfservice3.SeeTheDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheKnowledgeBaseInDeletedTicket();
    }
    @Test
    public void SeeTheItemsInDeletedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheDeletedTicket();
        Thread.sleep(1000);
//        ticketselfservice3.ClickOnTheBlankInClosedTicket();
//        Thread.sleep(1000);
        ticketselfservice3.SeeTheDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheItemInDeletedTicket();
    }
    @Test
    public void SeeTheAllInDeletedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheDeletedTicket();
        Thread.sleep(1000);
//        ticketselfservice3.ClickOnTheBlankInClosedTicket();
//        Thread.sleep(1000);
        ticketselfservice3.SeeTheDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheAllInDeletedTicket();
    }
    @Test
    public void SeeTheBlankInDeletedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheBlankInDeletedTicket();

    }

    @Test
    public void SearchTheNewTicketInDeletedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheDeletedTicket();
        Thread.sleep(1000);
//        ticketselfservice2.ClickOnTheBlankInSolvedTicket();
//        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheSearchNewTicketinDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheSelectTheSearchNewTicketInDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.SelectTheeSearchNewTicketInDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.AgainClickOnTheSearchNewTicketInDeletedTicket();
    }
    @Test
    public void SeeTheTicketListInDeletedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheDeletedTicket();
        Thread.sleep(1000);
//        ticketselfservice3.ClickOnTheBlankInClosedTicket();
//        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheListInDeletedTicket();
        Thread.sleep(2000);
        ticketselfservice3.ClickOnClosePanelInDeletedTicket();
    }
    @Test
    public void AddTheRuleInDeletedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnAddRuleInDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheRuleStatusInDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.SelectRuleStatusInDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.AgainClickOnTheSearchNewTicketInDeletedTicket();
    }
    @Test
    public void DeleteTheRuleInDeletedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnAddRuleInDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheRuleStatusInDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.SelectRuleStatusInDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.AgainClickOnTheSearchNewTicketInDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.DeleteTheRuleInDeletedTicket();
    }
    @Test
    public void AddTheGlobalRuleInDeletedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.AddTheGlobalTheRuleInDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickTheGlobalTheRuleStatusInDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.SelectTheGlobalTheRuleStatusInDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.AgainClickOnTheSearchNewTicketInDeletedTicket();
        Thread.sleep(1000);

    }
    @Test
    public void DeleteTheGlobalRuleInDeletedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.AddTheGlobalTheRuleInDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickTheGlobalTheRuleStatusInDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.SelectTheGlobalTheRuleStatusInDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.AgainClickOnTheSearchNewTicketInDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.DeleteTheGlobalTheRuleInDeletedTicket();
    }
    @Test
    public void AddTheGroupInDeletedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.AddTheGroupInDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheGroupStatusInDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.SelectTheGroupStatusInDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.AgainClickOnTheSearchNewTicketInDeletedTicket();
    }
    @Test
    public void DeleteTheGroupInDeletedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.AddTheGroupInDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheGroupStatusInDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.SelectTheGroupStatusInDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.AgainClickOnTheSearchNewTicketInDeletedTicket();
        Thread.sleep(2000);
        ticketselfservice3.DeleteTheGroupInDeletedTicket();
    }
    @Test
    public void SaveCurrentSearchInDeletedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheSaveCurrentSearchInDeletedTicket();
        Thread.sleep(2000);
        ticketselfservice3.EnterTheNameOfSaveCurrentSearchInDeletedTicket("Test9");
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheAddSaveCurrentSearchInDeletedTicket();

    }
    @Test
    public void SeeTheShowAsMapInDeletedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheShowAsMapInDeletedTicket();
        Thread.sleep(2000);
        ticketselfservice3.ClickOnTheShowAsMapInDeletedTicket();
    }
    @Test
    public void SeeTheShowTrasbinInDeletedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheTrasBinInDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheTrasBinInDeletedTicket();
    }
    @Test
    public void SeeTheShowToggleSearchInDeletedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheShowToggleSearchInDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheShowToggleSearchInDeletedTicket();
    }
    @Test
    public void ChangeTheRowandPageInDeletedTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3=new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.clickonTheDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheRowandPageInDeletedTicket();
        Thread.sleep(1000);
        ticketselfservice3.SelectTheRowandPageInDeletedTicket();
    }

    @Test
    public void ClickOnTheTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3 = new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheTicket();
    }
    @Test
    public void SeeTheTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3 = new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheTicket();
        Thread.sleep(1000);
        ticketselfservice3.SeeTheTicket();
    }
    @Test
    public void SeeTheTicketDetailsTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3 = new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheTicket();
        Thread.sleep(1000);
        ticketselfservice3.SeeTheTicket();
        Thread.sleep(1000);
        ticketselfservice3.SeeTTheTicketDetailsInTicket();
    }
    @Test
    public void SeeTheActorsInTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3 = new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheTicket();
        Thread.sleep(1000);
        ticketselfservice3.SeeTheTicket();
        Thread.sleep(1000);
        ticketselfservice3.SeeTheActorsInTicket();
    }
    @Test
    public void SeeTheServiceLevelsInTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3 = new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheTicket();
        Thread.sleep(1000);
        ticketselfservice3.SeeTheTicket();
        Thread.sleep(1000);
        ticketselfservice3.SeeTheServiceLevelsInTicket();
        Thread.sleep(1000);
        ticketselfservice3.SeeTheServiceLevelsInTicket();
    }
    @Test
    public void SeeTheLinkedTicketInTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3 = new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheTicket();
        Thread.sleep(1000);
        ticketselfservice3.SeeTheTicket();
        Thread.sleep(1000);
        ticketselfservice3.SeeTheLinkedTicketInTicket();
    }
    @Test
    public void SelectTheTimeLineFilterInTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3 = new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheTicket();
        Thread.sleep(1000);
        ticketselfservice3.SeeTheTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTimeLineFilterinTicket();
        Thread.sleep(1000);
        ticketselfservice3.SelectTheTimeLineFilterinTicket();
        Thread.sleep(1000);
        ticketselfservice3.SelectTheTimeLineFilterinTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTimeLineFilterinTicket();
    }
    @Test
    public void AnswerTheTicketInTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3 = new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheTicket();
        Thread.sleep(1000);
        ticketselfservice3.SeeTheTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickAnswerInTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickAnswerDescriptionofTicket();
        Thread.sleep(1000);
        ticketselfservice3.SelectNumberDescriptionOfAnswerInTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickAddOfAnswerinTicket();
    }
    @Test
    public void SeeTheStatisticsInTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3 = new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheTicket();
        Thread.sleep(1000);
        ticketselfservice3.SeeTheTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheStatisticsInTicket();
    }
    @Test
    public void SeeTheApprovalInTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3 = new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheTicket();
        Thread.sleep(1000);
        ticketselfservice3.SeeTheTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheApprovalInTicket();
    }
    @Test
    public void SeeTheKnowledgeBaseInTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3 = new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheTicket();
        Thread.sleep(1000);
        ticketselfservice3.SeeTheTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheKnowledgeBaseInTicket();
    }
    @Test
    public void SeeTheItemsInTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3 = new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheTicket();
        Thread.sleep(1000);
        ticketselfservice3.SeeTheTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheItemInTicket();
    }
    @Test
    public void SeeTheAllInTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3 = new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheTicket();
        Thread.sleep(1000);
        ticketselfservice3.SeeTheTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheAllInTicket();
    }
    @Test
    public void SeeTheBlankInTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3 = new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheBlankInTicket();

    }
    @Test
    public void SearchTheNewTicketInTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3 = new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheTicket();
        Thread.sleep(1000);
//        ticketselfservice2.ClickOnTheBlankInSolvedTicket();
//        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheSearchNewTicketinTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheSelectTheSearchNewTicketInTicket();
        Thread.sleep(1000);
        ticketselfservice3.SelectTheeSearchNewTicketInTicket();
        Thread.sleep(1000);
        ticketselfservice3.AgainClickOnTheSearchNewTicketInTicket();
    }
    @Test
    public void SeeTheTicketListInTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3 = new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheListInTicket();
        Thread.sleep(2000);
        ticketselfservice3.ClickOnClosePanelInTicket();
    }
    @Test
    public void AddTheRuleInTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3 = new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnAddRuleInTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheRuleStatusInTicket();
        Thread.sleep(1000);
        ticketselfservice3.SelectRuleStatusInTicket();
        Thread.sleep(1000);
        ticketselfservice3.AgainClickOnTheSearchNewTicketInTicket();
    }
    @Test
    public void DeleteTheRuleInTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3 = new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnAddRuleInTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheRuleStatusInTicket();
        Thread.sleep(1000);
        ticketselfservice3.SelectRuleStatusInTicket();
        Thread.sleep(1000);
        ticketselfservice3.AgainClickOnTheSearchNewTicketInTicket();
        Thread.sleep(1000);
        ticketselfservice3.DeleteTheRuleInTicket();
    }
    @Test
    public void AddTheGlobalRuleInTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3 = new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheTicket();
        Thread.sleep(1000);
        ticketselfservice3.AddTheGlobalTheRuleInTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickTheGlobalTheRuleStatusInTicket();
        Thread.sleep(1000);
        ticketselfservice3.SelectTheGlobalTheRuleStatusInTicket();
        Thread.sleep(1000);
        ticketselfservice3.AgainClickOnTheSearchNewTicketInTicket();

    }
    @Test
    public void DeleteTheGlobalRuleInTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3 = new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheTicket();
        Thread.sleep(1000);
        ticketselfservice3.AddTheGlobalTheRuleInTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickTheGlobalTheRuleStatusInTicket();
        Thread.sleep(1000);
        ticketselfservice3.SelectTheGlobalTheRuleStatusInTicket();
        Thread.sleep(1000);
        ticketselfservice3.AgainClickOnTheSearchNewTicketInTicket();
        Thread.sleep(1000);
        ticketselfservice3.DeleteTheGlobalTheRuleInTicket();
    }
    @Test
    public void AddTheGroupInTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3 = new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheTicket();
        Thread.sleep(1000);
        ticketselfservice3.AddTheGroupInTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheGroupStatusInTicket();
        Thread.sleep(1000);
        ticketselfservice3.SelectTheGroupStatusInTicket();
        Thread.sleep(1000);
        ticketselfservice3.AgainClickOnTheSearchNewTicketInTicket();
    }
    @Test
    public void DeleteTheGroupInTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3 = new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheTicket();
        Thread.sleep(1000);
        ticketselfservice3.AddTheGroupInTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheGroupStatusInTicket();
        Thread.sleep(1000);
        ticketselfservice3.SelectTheGroupStatusInTicket();
        Thread.sleep(1000);
        ticketselfservice3.AgainClickOnTheSearchNewTicketInTicket();
        Thread.sleep(2000);
        ticketselfservice3.DeleteTheGroupInTicket();
    }
    @Test
    public void SaveCurrentSearchInTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3 = new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheSaveCurrentSearchInTicket();
        Thread.sleep(2000);
        ticketselfservice3.EnterTheNameOfSaveCurrentSearchInTicket("Test9");
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheAddSaveCurrentSearchInTicket();

    }
    @Test
    public void SeeTheShowAsMapInTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3 = new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheShowAsMapInTicket();
        Thread.sleep(2000);
        ticketselfservice3.ClickOnTheShowAsMapInTicket();
    }
    @Test
    public void SeeTheShowTrasbinInTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3 = new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheTrasBinInTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheTrasBinInTicket();
    }
    @Test
    public void SeeTheShowToggleSearchInTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3 = new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheShowToggleSearchInTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheShowToggleSearchInTicket();
    }
    @Test
    public void ChangeTheRowandPageInTicketTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3 = new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheTicket();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheRowandPageInTicket();
        Thread.sleep(1000);
        ticketselfservice3.SelectTheRowandPageInTicket();
    }
    @Test
    public void ClickOnTheFAQTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3 = new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
ticketselfservice3.ClickOnTheFAQ();
    }
    @Test
    public void SeeTheRecentEntitesInFAQTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3 = new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheFAQ();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnRecentEntities();
        Thread.sleep(1000);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 900);");
    }
    @Test
    public void SeeTheLastUpdateEntitesInFAQTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3 = new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheFAQ();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnLastUpdateEntities();
        Thread.sleep(1000);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 900);");

    }
    @Test
    public void SeeTheMostPopularQuestionsInFAQTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3 = new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheFAQ();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheMostPopularQuestions();
        Thread.sleep(1000);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 900);");

    }
    @Test
    public void SeeTheBrowseInFAQTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3 = new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheFAQ();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheBrowse();
    }
    @Test
    public void SearcheTheEntitesInFAQTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3 = new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheFAQ();
        Thread.sleep(1000);
        ticketselfservice3.EnterTheSearchEntites("How to update personal Information in Helpion");
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheSearch();
    }
    @Test
    public void ClickOnGetYoutubetutorialInFAQTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3 = new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheFAQ();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheBrowse();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheGetyoutubetutorial();
    }
    @Test
    public void CheckTheRootCategoryInFAQTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3 = new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheFAQ();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheBrowse();
        Thread.sleep(1000);
ticketselfservice3.EnterTheRootCategory("How to update personal Information in Helpion");
    }
    @Test
    public void ChangeTheDisplayNumberOfItemInFAQTest() throws IOException, InterruptedException {
        ticketselfservice3 ticketselfservice3 = new ticketselfservice3(driver);
        ticketselfservice3.enterUsername("Helpion");
        ticketselfservice3.enterPassword("Helpion@24#");
        ticketselfservice3.clickLogin();
        Thread.sleep(500);
        ticketselfservice3.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheFAQ();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheBrowse();
        Thread.sleep(1000);
        ticketselfservice3.ClickOnTheChangeTheNumberOfItemInFAQ();
        Thread.sleep(1000);
        ticketselfservice3.SelectOnTheChangeTheNumberOfItemInFAQ();
    }

    @AfterMethod
    public void teardown() {
        driver.quit();
    }



}
