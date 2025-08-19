package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;

public class ticketselfservicetest2 {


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
    public void ClickOnPendingTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2=new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonThePendingTicket();
    }
    @Test
    public void SeeThePendingTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2=new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonThePendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.SeeThePendingTicket();
    }
    @Test
    public void SeeThePendingTicketDetailsTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2=new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonThePendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.SeeThePendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.SeeTTheTicketDetailInPendingTicket();
    }
    @Test
    public void SeeTheActorsInPendingTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2=new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonThePendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.SeeThePendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.SeeTheActorsInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.SeeTheActorsInPendingTicket();
    }
    @Test
    public void SeeTheServiceLevelsInPendingTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2=new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonThePendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.SeeThePendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.SeeTheServiceLevelsInPendingTicket();
    }
    @Test
    public void SeeTheLinkedTicketInPendingTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2 = new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonThePendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.SeeThePendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.SeeTheLinkedTicketInPendingTicket();
    }
    @Test
    public void AnswerTheTicketInPendingTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2 = new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonThePendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.SeeThePendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickAnswerInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickAnswerDescriptionofPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.SelectNumberDescriptionOfAnswerInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickAddOfAnswerinPendingTicket();
    }
    @Test
    public void SelectTheTimeLineFilterInPendingTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2 = new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonThePendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.SeeThePendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTimeLineFilterinPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.SelectTheTimeLineFilterinPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.SelectTheTimeLineFilterinPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTimeLineFilterinPendingTicket();
    }
    @Test
    public void SeeTheStatisticsInPendingTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2 = new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonThePendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.SeeThePendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheStatisticsInPendingTicket();
    }
    @Test
    public void SeeTheApprovalInPendingTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2 = new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonThePendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.SeeThePendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheApprovalInPendingTicket();
    }
    @Test
    public void SeeTheKnowledgeBaseInPendingTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2 = new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonThePendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.SeeThePendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheKnowledgeBaseInPendingTicket();
    }
    @Test
    public void SeeTheItemsInPendingTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2 = new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonThePendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.SeeThePendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheItemInPendingTicket();
    }
    @Test
    public void SeeTheAllInPendingTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2 = new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonThePendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.SeeThePendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheAllInPendingTicket();
    }

    @Test
    public void SearchTheNewTicketInPendingTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2 = new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonThePendingTicket();
        Thread.sleep(1000);
//        ticketselfservice2.ClickOnTheBlankInPendingTicket();
//        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheSearchNewTicketinPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheSelectTheSearchNewTicketInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.SelectTheeSearchNewTicketInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.AgainClickOnTheSearchNewTicketInPendingTicket();
    }
    @Test
    public void SeeTheTicketListInPendingTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2 = new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonThePendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheListInPendingTicket();
        Thread.sleep(2000);
        ticketselfservice2.ClickOnClosePanelInPendingTicket();
    }
    @Test
    public void AddTheRuleInPendingTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2 = new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonThePendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInPendingTicket();
        Thread.sleep(1000);
        Thread.sleep(1000);
        ticketselfservice2.ClickOnAddRuleInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheRuleStatusInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.SelectRuleStatusInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.AgainClickOnTheSearchNewTicketInPendingTicket();
    }
    @Test
    public void DeleteTheRuleInPendingTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2 = new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonThePendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnAddRuleInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheRuleStatusInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.SelectRuleStatusInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.AgainClickOnTheSearchNewTicketInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.DeleteTheRuleInPendingTicket();
    }
    @Test
    public void AddTheGlobalRuleInPendingTicketTest() throws IOException, InterruptedException {
            ticketselfservice2 ticketselfservice2 = new ticketselfservice2(driver);
            ticketselfservice2.enterUsername("Helpion");
            ticketselfservice2.enterPassword("Helpion@24#");
            ticketselfservice2.clickLogin();
            Thread.sleep(500);
            ticketselfservice2.clickonTheHome();
            Thread.sleep(1000);
            ticketselfservice2.clickonThePendingTicket();
            Thread.sleep(1000);
            ticketselfservice2.ClickOnTheBlankInPendingTicket();
            Thread.sleep(1000);
            ticketselfservice2.AddTheGlobalTheRuleInPendingTicket();
            Thread.sleep(1000);
            ticketselfservice2.ClickTheGlobalTheRuleStatusInPendingTicket();
           Thread.sleep(1000);
           ticketselfservice2.SelectTheGlobalTheRuleStatusInPendingTicket();
           Thread.sleep(1000);
           ticketselfservice2.AgainClickOnTheSearchNewTicketInPendingTicket();
           Thread.sleep(1000);

    }
    @Test
    public void DeleteTheGlobalRuleInPendingTicketTest() throws IOException, InterruptedException {
            ticketselfservice2 ticketselfservice2 = new ticketselfservice2(driver);
            ticketselfservice2.enterUsername("Helpion");
            ticketselfservice2.enterPassword("Helpion@24#");
            ticketselfservice2.clickLogin();
            Thread.sleep(500);
            ticketselfservice2.clickonTheHome();
            Thread.sleep(1000);
            ticketselfservice2.clickonThePendingTicket();
            Thread.sleep(1000);
            ticketselfservice2.ClickOnTheBlankInPendingTicket();
            Thread.sleep(1000);
            ticketselfservice2.AddTheGlobalTheRuleInPendingTicket();
            Thread.sleep(1000);
            ticketselfservice2.ClickTheGlobalTheRuleStatusInPendingTicket();
            Thread.sleep(1000);
            ticketselfservice2.SelectTheGlobalTheRuleStatusInPendingTicket();
            Thread.sleep(1000);
            ticketselfservice2.AgainClickOnTheSearchNewTicketInPendingTicket();
            Thread.sleep(1000);
            ticketselfservice2.DeleteTheGlobalTheRuleInPendingTicket();
    }
    @Test
    public void AddTheGroupInPendingTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2 = new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonThePendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.AddTheGroupInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheGroupStatusInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.SelectTheGroupStatusInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.AgainClickOnTheSearchNewTicketInPendingTicket();
    }
    @Test
    public void DeleteTheGroupInPendingTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2 = new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonThePendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.AddTheGroupInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheGroupStatusInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.SelectTheGroupStatusInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.AgainClickOnTheSearchNewTicketInPendingTicket();
        Thread.sleep(2000);
        ticketselfservice2.DeleteTheGroupInPendingTicket();
    }
    @Test
    public void SaveCurrentSearchInPendingTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2 = new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonThePendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheSaveCurrentSearchInPendingTicket();
        Thread.sleep(2000);
        ticketselfservice2.EnterTheNameOfSaveCurrentSearchInPendingTicket("Test5");
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheAddSaveCurrentSearchInPendingTicket();

    }
    @Test
    public void SeeTheShowAsMapInPendingTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2 = new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonThePendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheShowAsMapInPendingTicket();
        Thread.sleep(2000);
        ticketselfservice2.ClickOnTheShowAsMapInPendingTicket();
    }
    @Test
    public void SeeTheShowTrasbinInPendingTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2 = new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonThePendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheTrasBinInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheTrasBinInPendingTicket();
    }
    @Test
    public void SeeTheShowToggleSearchInPendingTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2 = new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonThePendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheShowToggleSearchInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheShowToggleSearchInPendingTicket();
    }
    @Test
    public void ChangeTheRowandPageInPendingTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2 = new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonThePendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheRowandPageInPendingTicket();
        Thread.sleep(1000);
        ticketselfservice2.SelectTheRowandPageInPendingTicket();
    }
    @Test
    public void ClickOnSolvedTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2=new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonTheSolvedTicket();
    }
    @Test
    public void SeeTheSolvedTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2=new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonTheSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.SeeTheSolvedTicket();
    }
    @Test
    public void SeeTTheSolvedTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2=new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonTheSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.SeeTheSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.SeeTheTicketDetailInSolvedTicket();
    }
    @Test
    public void SeeTheActorsInSolvedTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2=new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonTheSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.SeeTheSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.SeeTheActorsInSolvedTicket();
       }
    @Test
    public void SeeTheServiceLevelsInSolvedTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2=new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonTheSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.SeeTheSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.SeeTheServiceLevelsInSolvedTicket();
    }
    @Test
    public void SeeTheLinkedTicketInSolvedTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2=new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonTheSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.SeeTheSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.SeeTheLinkedTicketInSolvedTicket();
    }
    @Test
    public void AnswerTheTicketInSolvedTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2=new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonTheSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.SeeTheSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickAnswerInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickAnswerDescriptionofSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.SelectNumberDescriptionOfAnswerInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickAddOfAnswerinSolvedTicket();
    }
    @Test
    public void SelectTheTimeLineFilterInSolvedTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2=new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonTheSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.SeeTheSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTimeLineFilterinSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.SelectTheTimeLineFilterinSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.SelectTheTimeLineFilterinSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTimeLineFilterinSolvedTicket();
    }
    @Test
    public void SeeTheStatisticsInSolvedTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2=new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonTheSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.SeeTheSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheStatisticsInSolvedTicket();
    }
    @Test
    public void SeeTheApprovalInSolvedTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2=new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonTheSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.SeeTheSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheApprovalInSolvedTicket();
    }
    @Test
    public void SeeTheKnowledgeBaseInSolvedTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2=new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonTheSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.SeeTheSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheKnowledgeBaseInSolvedTicket();
    }
    @Test
    public void SeeTheItemsInSolvedTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2=new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonTheSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.SeeTheSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheItemInSolvedTicket();
    }
    @Test
    public void SeeTheAllInSolvedTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2=new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonTheSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.SeeTheSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheAllInSolvedTicket();
    }
    @Test
    public void SearchTheNewTicketInSolvedTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2=new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonTheSolvedTicket();
        Thread.sleep(1000);
//        ticketselfservice2.ClickOnTheBlankInSolvedTicket();
//        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheSearchNewTicketinSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheSelectTheSearchNewTicketInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.SelectTheeSearchNewTicketInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.AgainClickOnTheSearchNewTicketInSolvedTicket();
    }
    @Test
    public void SeeTheTicketListInSolvedTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2=new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonTheSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheListInSolvedTicket();
        Thread.sleep(2000);
        ticketselfservice2.ClickOnClosePanelInSolvedTicket();
    }
    @Test
    public void AddTheRuleInSolvedTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2=new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonTheSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnAddRuleInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheRuleStatusInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.SelectRuleStatusInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.AgainClickOnTheSearchNewTicketInSolvedTicket();
    }
    @Test
    public void DeleteTheRuleInSolvedTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2=new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonTheSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnAddRuleInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheRuleStatusInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.SelectRuleStatusInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.AgainClickOnTheSearchNewTicketInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.DeleteTheRuleInSolvedTicket();
    }
    @Test
    public void AddTheGlobalRuleInSolvedTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2=new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonTheSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.AddTheGlobalTheRuleInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickTheGlobalTheRuleStatusInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.SelectTheGlobalTheRuleStatusInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.AgainClickOnTheSearchNewTicketInSolvedTicket();
        Thread.sleep(1000);

    }
    @Test
    public void DeleteTheGlobalRuleInSolvedTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2=new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonTheSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.AddTheGlobalTheRuleInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickTheGlobalTheRuleStatusInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.SelectTheGlobalTheRuleStatusInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.AgainClickOnTheSearchNewTicketInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.DeleteTheGlobalTheRuleInSolvedTicket();
    }
    @Test
    public void AddTheGroupInSolvedTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2=new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonTheSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.AddTheGroupInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheGroupStatusInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.SelectTheGroupStatusInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.AgainClickOnTheSearchNewTicketInSolvedTicket();
    }
    @Test
    public void DeleteTheGroupInSolvedTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2=new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonTheSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.AddTheGroupInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheGroupStatusInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.SelectTheGroupStatusInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.AgainClickOnTheSearchNewTicketInSolvedTicket();
        Thread.sleep(2000);
        ticketselfservice2.DeleteTheGroupInSolvedTicket();
    }
    @Test
    public void SaveCurrentSearchInSolvedTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2=new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonTheSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheSaveCurrentSearchInSolvedTicket();
        Thread.sleep(2000);
        ticketselfservice2.EnterTheNameOfSaveCurrentSearchInSolvedTicket("Test7");
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheAddSaveCurrentSearchInSolvedTicket();

    }
    @Test
    public void SeeTheShowAsMapInSolvedTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2=new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonTheSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheShowAsMapInSolvedTicket();
        Thread.sleep(2000);
        ticketselfservice2.ClickOnTheShowAsMapInSolvedTicket();
    }
    @Test
    public void SeeTheShowTrasbinInSolvedTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2=new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonTheSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheTrasBinInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheTrasBinInSolvedTicket();
    }
    @Test
    public void SeeTheShowToggleSearchInSolvedTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2=new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonTheSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheShowToggleSearchInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheShowToggleSearchInSolvedTicket();
    }
    @Test
    public void ChangeTheRowandPageInSolvedTicketTest() throws IOException, InterruptedException {
        ticketselfservice2 ticketselfservice2=new ticketselfservice2(driver);
        ticketselfservice2.enterUsername("Helpion");
        ticketselfservice2.enterPassword("Helpion@24#");
        ticketselfservice2.clickLogin();
        Thread.sleep(500);
        ticketselfservice2.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice2.clickonTheSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheBlankInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.ClickOnTheRowandPageInSolvedTicket();
        Thread.sleep(1000);
        ticketselfservice2.SelectTheRowandPageInSolvedTicket();
    }

    @AfterMethod
    public void teardown() {
        driver.quit();
    }

















    }
