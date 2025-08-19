package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;

public class ticketselfservicetest {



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
    public void ClickOnProcessingTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.clickonTheProcessingTicket();
    }
    @Test
    public void SeeTheProcessingTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.clickonTheProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.SeeTheProcessingTicket();
    }
    @Test
    public void SeeTheProcessingTicketDetailsTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.clickonTheProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.SeeTheProcessingTicket();
        Thread.sleep(2000);
        ticketselfservice.SeeTheProcessingTicketDetails();
    }
    @Test
    public void AnswerTheProcessingTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.clickonTheProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.SeeTheProcessingTicket();
        Thread.sleep(2000);
        ticketselfservice.ClickOnAnswerTheProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheAnswerTheDescriptioninProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.SelectTheNumberDescriptionOfAnswerinProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickAddOfAnswerinProcessingTicket();
    }
    @Test
    public void SetTheTimeLineFilterForTheProcessingTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.clickonTheProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.SeeTheProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheTimelineFilterOfProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.SelectTheTimelineFilterOfProcessingTicket();
        Thread.sleep(2000);
        ticketselfservice.SelectTheTimelineFilterOfProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheTimelineFilterOfProcessingTicket();
    }
    @Test
    public void SeeTheActorOfTheProcessingTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.clickonTheProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.SeeTheProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheActorOfProcessingTicket();
        Thread.sleep(1000);
    }
    @Test
    public void SeeTheServiceLevelOfTheProcessingTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.clickonTheProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.SeeTheProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheServiceLevelOfProcessingTicket();
        Thread.sleep(1000);
    }
    @Test
    public void SeeTheLinkedTicketOfTheProcessingTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.clickonTheProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.SeeTheProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheLinkedTicketsOfProcessingTicket();
        Thread.sleep(1000);
    }
    @Test
    public void ClickOnTheStatisticsInProcessingTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.clickonTheProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.SeeTheProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheStatisticsinProcessingTicket();
        Thread.sleep(1000);
    }
    @Test
    public void ClickOnTheApprovalInProcessingTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.clickonTheProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.SeeTheProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheApprovalinProcessingTicket();
        Thread.sleep(1000);
    }
    @Test
    public void ClickOnTheKnowledgeBaseInProcessingTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.clickonTheProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.SeeTheProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheKnowledgeBaseinProcessingTicket();
        Thread.sleep(1000);
    }
    @Test
    public void ClickOnTheItemInProcessingTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.clickonTheProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.SeeTheProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheIteminProcessingTicket();
        Thread.sleep(1000);
    }
    @Test
    public void ClickOnTheAllInProcessingTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.clickonTheProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.SeeTheProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheAllinProcessingTicket();
        Thread.sleep(1000);
    }
    @Test
    public void SearchTheNewTicketInProcessingTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.clickonTheProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheSearchNewTicketinProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheSelectTheSearchNewTicketInProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.SelectTheeSearchNewTicketInProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.AgainClickOnTheSearchNewTicketInProcessingTicket();
    }
    @Test
    public void SeeTheTicketListInProcessingTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.clickonTheProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheListInProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnClosePanelInProcessingTicket();
    }
    @Test
    public void AddTheRuleInProcessingTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.clickonTheProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnAddRuleInProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheRuleStatusInProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.SelectRuleStatusInProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.AgainClickOnTheSearchNewTicketInProcessingTicket();
    }
    @Test
    public void DeleteTheRuleInProcessingTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.clickonTheProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnAddRuleInProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheRuleStatusInProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.SelectRuleStatusInProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.AgainClickOnTheSearchNewTicketInProcessingTicket();
        Thread.sleep(2000);
        ticketselfservice.DeleteTheRuleInProcessingTicket();
    }
    @Test
    public void AddTheGlobalRuleInProcessingTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.clickonTheProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.AddTheGlobalTheRuleInProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickTheGlobalTheRuleStatusInProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.SelectTheGlobalTheRuleStatusInProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.AgainClickOnTheSearchNewTicketInProcessingTicket();
    }
    @Test
    public void DeleteTheGlobalRuleInProcessingTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.clickonTheProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.AddTheGlobalTheRuleInProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickTheGlobalTheRuleStatusInProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.SelectTheGlobalTheRuleStatusInProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.AgainClickOnTheSearchNewTicketInProcessingTicket();
        Thread.sleep(2000);
        ticketselfservice.DeleteTheGlobalTheRuleInProcessingTicket();
    }

    @Test
    public void AddTheGroupInProcessingTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.clickonTheProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.AddTheGroupInProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheGroupStatusInProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.SelectTheGroupStatusInProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.AgainClickOnTheSearchNewTicketInProcessingTicket();
    }

    @Test
    public void DeleteTheGroupInProcessingTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.clickonTheProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.AddTheGroupInProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheGroupStatusInProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.SelectTheGroupStatusInProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.AgainClickOnTheSearchNewTicketInProcessingTicket();
        Thread.sleep(2000);
        ticketselfservice.DeleteTheGroupInProcessingTicket();
    }
    @Test
    public void SaveCurrentSearchInProcessingTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.clickonTheProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheSaveCurrentSearchInProcessingTicket();
        Thread.sleep(2000);
        ticketselfservice.EnterTheNameOfSaveCurrentSearchInProcessingTicket("Test3");
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheAddSaveCurrentSearchInProcessingTicket();

    }
    @Test
    public void SeeTheBlankInProcessingTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.clickonTheProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheBlankInProcessingTicket();

    }
    @Test
    public void SeeTheShowAsMapInProcessingTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.clickonTheProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheShowAsMapInProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheShowAsMapInProcessingTicket();
    }
    @Test
    public void SeeTheShowTrasbinInProcessingTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.clickonTheProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheTrasBinInProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheTrasBinInProcessingTicket();
    }
    @Test
    public void SeeTheShowToggleSearchInProcessingTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.clickonTheProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheShowToggleSearchInProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheShowToggleSearchInProcessingTicket();
    }
    @Test
    public void ChangeTheRowandPageInProcessingTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.clickonTheProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheRowandPageInProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.SelectTheRowandPageInProcessingTicket();
    }
    @Test
    public void ClickOnPlannedTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.ClickOnThePlannedTicket();
    }
    @Test
    public void SeeThePlannedTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.ClickOnThePlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheBlankInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.SeeTheInPlannedTicket();
    }
    @Test
    public void SeeTheTicketDetailsInPlannedTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.ClickOnThePlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheBlankInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.SeeTheInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.SeeTTheTicketDetailInPlannedTicket();
    }
    @Test
    public void SeeTheActorsInPlannedTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.ClickOnThePlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheBlankInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.SeeTheInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.SeeTTheActorsInPlannedTicket();
    }
    @Test
    public void SeeTheServiceLevelsInPlannedTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.ClickOnThePlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheBlankInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.SeeTheInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.SeeTTheServiceLevelsInPlannedTicket();
    }
    @Test
    public void SeeTheLinkedTicketInPlannedTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.ClickOnThePlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheBlankInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.SeeTheInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.SeeTTheLinkedTicketInPlannedTicket();
    }
    @Test
    public void AnswerTheTicketInPlannedTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.ClickOnThePlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheBlankInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.SeeTheInPlannedTicket();
        Thread.sleep(1000);
ticketselfservice.ClickAnswerInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickAnswerDescriptionofPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.SelectNumberDescriptionOfAnswerInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickAddOfAnswerinPlannedTicket();
    }
    @Test
    public void SelectTheTimeLineFilterInPlannedTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.ClickOnThePlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheBlankInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.SeeTheInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTimeLineFilterinPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.SelectTheTimeLineFilterinPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.SelectTheTimeLineFilterinPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTimeLineFilterinPlannedTicket();
    }
    @Test
    public void SeeTheStatisticsInPlannedTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.ClickOnThePlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheBlankInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.SeeTheInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheStatisticsInPlannedTicket();
    }
    @Test
    public void SeeTheApprovalInPlannedTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.ClickOnThePlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheBlankInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.SeeTheInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheApprovalInPlannedTicket();
    }
    @Test
    public void SeeTheKnowledgeBaseInPlannedTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.ClickOnThePlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheBlankInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.SeeTheInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheKnowledgeBaseInPlannedTicket();
    }
    @Test
    public void SeeTheItemInPlannedTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.ClickOnThePlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheBlankInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.SeeTheInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheItemInPlannedTicket();
    }
    @Test
    public void SeeTheAllDetailsInPlannedTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.ClickOnThePlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheBlankInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.SeeTheInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheAllInPlannedTicket();
    }
    @Test
    public void SearchTheNewTicketInPlannedTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.ClickOnThePlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheSearchNewTicketinPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheSelectTheSearchNewTicketInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.SelectTheeSearchNewTicketInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.AgainClickOnTheSearchNewTicketInPlannedTicket();
    }
    @Test
    public void SeeTheTicketListInPlannedTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.ClickOnThePlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheListInPlannedTicket();
        Thread.sleep(2000);
        ticketselfservice.ClickOnClosePanelInPlannedTicket();
    }
    @Test
    public void AddTheRuleInPlannedTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.ClickOnThePlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheBlankInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnAddRuleInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheRuleStatusInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.SelectRuleStatusInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.AgainClickOnTheSearchNewTicketInPlannedTicket();
    }
    @Test
    public void DeleteTheRuleInPlannedTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.ClickOnThePlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheBlankInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnAddRuleInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheRuleStatusInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.SelectRuleStatusInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.AgainClickOnTheSearchNewTicketInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.DeleteTheRuleInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheBlankInPlannedTicket();

    }
    @Test
    public void AddTheGlobalRuleInPlannedTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.ClickOnThePlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheBlankInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.AddTheGlobalTheRuleInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickTheGlobalTheRuleStatusInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.SelectTheGlobalTheRuleStatusInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.AgainClickOnTheSearchNewTicketInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheBlankInPlannedTicket();
    }
    @Test
    public void DeleteTheGlobalRuleInPlannedTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.ClickOnThePlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheBlankInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.AddTheGlobalTheRuleInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickTheGlobalTheRuleStatusInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.SelectTheGlobalTheRuleStatusInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.AgainClickOnTheSearchNewTicketInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.DeleteTheGlobalTheRuleInPlannedTicket();
    }
    @Test
    public void AddTheGroupInPlannedTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.ClickOnThePlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheBlankInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.AddTheGroupInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheGroupStatusInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.SelectTheGroupStatusInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.AgainClickOnTheSearchNewTicketInPlannedTicket();
    }
    @Test
    public void DeleteTheGroupInPlannedTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.ClickOnThePlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheBlankInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.AddTheGroupInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheGroupStatusInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.SelectTheGroupStatusInPlannedTicket();
        Thread.sleep(2000);
        ticketselfservice.DeleteTheGroupInPlannedTicket();
    }
    @Test
    public void SaveCurrentSearchInPlannedTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.ClickOnThePlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheSaveCurrentSearchInPlannedTicket();
        Thread.sleep(2000);
        ticketselfservice.EnterTheNameOfSaveCurrentSearchInPlannedTicket("Test4");
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheAddSaveCurrentSearchInPlannedTicket();

    }

    @Test
    public void SeeTheShowAsMapInPlannedTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.ClickOnThePlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheBlankInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheShowAsMapInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheShowAsMapInPlannedTicket();
    }
    @Test
    public void SeeTheShowTrasbinInplannedTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.ClickOnThePlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheBlankInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheTrasBinInProcessingTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheTrasBinInProcessingTicket();
    }
    @Test
    public void SeeTheShowToggleSearchInPlannedTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.ClickOnThePlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheBlankInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheShowToggleSearchInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheShowToggleSearchInPlannedTicket();
    }
    @Test
    public void ChangeTheRowandPageInPlannedTicketTest() throws IOException, InterruptedException {
        ticketselfservice ticketselfservice = new ticketselfservice(driver);
        ticketselfservice.enterUsername("Helpion");
        ticketselfservice.enterPassword("Helpion@24#");
        ticketselfservice.clickLogin();
        Thread.sleep(500);
        ticketselfservice.clickonTheHome();
        Thread.sleep(1000);
        ticketselfservice.ClickOnThePlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheBlankInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.ClickOnTheRowandPageInPlannedTicket();
        Thread.sleep(1000);
        ticketselfservice.SelectTheRowandPageInPlannedTicket();
    }

    @AfterMethod
    public void teardown() {
        driver.quit();
    }




































































































}
