package org.example;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;

public class homepagetest {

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
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(3000);
        homepage.clickontheHH();
        Thread.sleep(1000);
        homepage.ClickOnMySetting();
        Thread.sleep(3000);
        homepage.ClickOnDeafaultProfile();
        Thread.sleep(2000);
        homepage.SelectTheDeafaultProfile();
        Thread.sleep(1000);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
        Thread.sleep(1000);
        homepage.ClickOnTheSave();
    }

    @Test
    public void ClickOnTheHomePageTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(3000);

        homepage.clickonTheHome();

        // extent.flush();
    }


    @Test
    public void ClickOnTheCreateTicketTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(3000);
        homepage.clickonTheHome();
        Thread.sleep(2000);
        homepage.clickonTheCreateTicket();
        // extent.flush();
    }

    @Test
    public void CreateNewTicketTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(3000);
//        homepage.clickonTheHome();
//        Thread.sleep(2000);
        homepage.clickonTheCreateTicket();
        Thread.sleep(1000);
        homepage.ClickOnTheType();
        Thread.sleep(1000);
        homepage.SelectTheType();
        Thread.sleep(1000);
        homepage.ClickOnTheCategory();
        Thread.sleep(1000);
        homepage.SelectTheType();
        Thread.sleep(1000);
        homepage.ClickOnWatcher();
        Thread.sleep(2000);
        homepage.SelectOnWatcher();
        Thread.sleep(2000);
        homepage.ClickOnLocation();
        Thread.sleep(2000);
        homepage.SelectOnLocation();
        Thread.sleep(1000);
        homepage.EnterTheTitle("Testing Purpose");
        Thread.sleep(1000);
        //homepage.EnterTheDescription("Testing Purpose");
        homepage.EnterTheDescription();
        Thread.sleep(1000);
        homepage.ClickOnEmoji();
        Thread.sleep(1000);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
        Thread.sleep(1000);
        homepage.ClickOnSubmit();
        Thread.sleep(1000);
        homepage.ClickOnTheOK();
        Thread.sleep(1000);
        homepage.ClickOnSubmit();
    }


    @Test
    public void ClickOnTicketWaitingForApprovalTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(3000);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheTickewaiting();

    }

    @Test
    public void ClickOnTheTicketTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(3000);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheTickewaiting();
        Thread.sleep(1000);
        homepage.ClickOnTheBlank();
        Thread.sleep(1000);
        homepage.ClickOnTheTicket();
    }

    @Test
    public void AnswerTheTicketTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(500);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheTickewaiting();
        Thread.sleep(1000);
        homepage.ClickOnTheBlank();
        Thread.sleep(1000);
        homepage.ClickOnTheTicket();
        Thread.sleep(2000);
        homepage.ClickOnTheAnswer();
        Thread.sleep(1000);
        homepage.ClickOnTheAnswerDescription();
        Thread.sleep(1000);
        homepage.ClickOnTheEnterTheNumberAnswer();
        Thread.sleep(1000);
        homepage.ClickOnTheADD();
    }

    @Test
    public void DoTheTimelineFilterTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheTickewaiting();
        Thread.sleep(1000);
        homepage.ClickOnTheBlank();
        Thread.sleep(1000);
        homepage.ClickOnTheTicket();
        Thread.sleep(2000);
        homepage.ClickOnTheTimeLineFilter();
        Thread.sleep(1000);
        homepage.SelectTheTimeLineFilter();
        Thread.sleep(1000);
        homepage.SelectTheTimeLineFilter();
        Thread.sleep(1000);
        homepage.ClickOnTheTimeLineFilter();
    }
    @Test
    public void SeeTheStaticsofTicketTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheTickewaiting();
        Thread.sleep(1000);
        homepage.ClickOnTheBlank();
        Thread.sleep(1000);
        homepage.ClickOnTheTicket();
        Thread.sleep(2000);
        homepage.ClickOnTheStatistics();

    }
    @Test
    public void SeeTheApprovalofTicketTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheTickewaiting();
        Thread.sleep(1000);
        homepage.ClickOnTheBlank();
        Thread.sleep(1000);
        homepage.ClickOnTheTicket();
        Thread.sleep(2000);
        homepage.ClickOnTheApprovals();
    }
    @Test
    public void SeeKonowledgebaseofTicketTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheTickewaiting();
        Thread.sleep(1000);
        homepage.ClickOnTheBlank();
        Thread.sleep(1000);
        homepage.ClickOnTheTicket();
        Thread.sleep(2000);
        homepage.ClickOnTheKnowledgebase();
    }
    @Test
    public void SeeItemofTicketTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheTickewaiting();
        Thread.sleep(1000);
        homepage.ClickOnTheBlank();
        Thread.sleep(1000);
        homepage.ClickOnTheTicket();
        Thread.sleep(2000);
        homepage.ClickOnTheItem();
    }
    @Test
    public void SeeAllTicketDetailsTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheTickewaiting();
        Thread.sleep(1000);
        homepage.ClickOnTheBlank();
        Thread.sleep(1000);
        homepage.ClickOnTheTicket();
        Thread.sleep(2000);
        homepage.ClickOnTheAll();
    }
    @Test
    public void SearchTheWaitingForApprovalTicketTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheTickewaiting();
        Thread.sleep(1000);
        homepage.ClickOnTheBlank();
        Thread.sleep(2000);
        homepage.ClickOnTheSearchWaitingForApproval();
        Thread.sleep(1000);
        homepage.CClickOnTheSearchWaitingForApproval();
        Thread.sleep(1000);
        homepage.AgainClickOnTheSearchWaitingApproval();

    }
    @Test
    public void SeeTheTicketListWaitingForApprovalTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheTickewaiting();
        Thread.sleep(1000);
        homepage.ClickOnTheBlank();
        Thread.sleep(2000);
        homepage.ClickOnTheListOfWaitingTicket();
        Thread.sleep(1000);
        homepage.ClickOnTheCloseThePanel();
    }
    @Test
    public void AddTheRuleInWaitingForApprovalTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheTickewaiting();
        Thread.sleep(1000);
        homepage.ClickOnTheBlank();
        Thread.sleep(2000);
        homepage.ClickOnTheAddRule();
    }
    @Test
    public void DeleteTheRuleInWaitingForApprovalTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheTickewaiting();
        Thread.sleep(1000);
        homepage.ClickOnTheBlank();
        Thread.sleep(2000);
        homepage.ClickOnTheAddRule();
        Thread.sleep(2000);
        homepage.ClickOnTheDeleteAddRule();
    }
    @Test
    public void AddTheGlobalRuleInWaitingForApprovalTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheTickewaiting();
        Thread.sleep(1000);
        homepage.ClickOnTheBlank();
        Thread.sleep(2000);
        homepage.ClickOnTheAddGlobalRule();

    }
    @Test
    public void DeleteTheGlobalRuleInWaitingForApprovalTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        // Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheTickewaiting();
        Thread.sleep(1000);
        homepage.ClickOnTheBlank();
        Thread.sleep(2000);
        homepage.ClickOnTheAddGlobalRule();
        Thread.sleep(2000);
        homepage.ClickOnTheDeleteAddRule();
    }
    @Test
    public void AddTheGroupInWaitingForApprovalTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheTickewaiting();
        Thread.sleep(1000);
        homepage.ClickOnTheBlank();
        Thread.sleep(2000);
        homepage.ClickOnTheAddGroup();
    }
    @Test
    public void DeleteTheGroupInWaitingForApprovalTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheTickewaiting();
        Thread.sleep(1000);
        homepage.ClickOnTheBlank();
        Thread.sleep(2000);
        homepage.ClickOnTheAddGroup();
        Thread.sleep(2000);
        homepage.ClickOnTheDeleteGroup();
    }
    @Test
    public void SaveTheCurrentSearchInWaitingForApprovalTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheTickewaiting();
        Thread.sleep(1000);
        homepage.ClickOnTheBlank();
        Thread.sleep(2000);
        homepage.ClickOnTheSaveCurrentSearch();
        Thread.sleep(1000);
        homepage.EnterTheNameSave("test");
        Thread.sleep(1000);
        homepage.ClickOnTheAddSave();
    }
    @Test
    public void ClickOnBlankInWaitingForApprovalTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheTickewaiting();
        Thread.sleep(1000);
        homepage.ClickOnTheBlank();
    }
    @Test
    public void ClickOnTheShowAsMapInWaitingForApprovalTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheTickewaiting();
        Thread.sleep(1000);
        homepage.ClickOnTheBlank();
        Thread.sleep(1000);
        homepage.ClickOnTheShowAsMap();
        Thread.sleep(2000);
        homepage.ClickOnTheShowAsMap();
    }
    @Test
    public void ShowTheTrasbinInWaitingForApprovalTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheTickewaiting();
        Thread.sleep(1000);
        homepage.ClickOnTheBlank();
        Thread.sleep(1000);
        homepage.ClickOnTheShowTrasbin();
        Thread.sleep(1000);
        homepage.ClickOnTheShowTrasbin();
    }
    @Test
    public void ShowTheToggleFilterInWaitingForApprovalTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheTickewaiting();
        Thread.sleep(1000);
        homepage.ClickOnTheBlank();
        Thread.sleep(1000);
        homepage.ClickOnTheShowToggleFilter();
        Thread.sleep(1000);
        homepage.ClickOnTheShowToggleFilter();
    }
    @Test
    public void ChangeTheRowandPageInWaitingForApprovalTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheTickewaiting();
        Thread.sleep(1000);
        homepage.ClickOnTheBlank();
        Thread.sleep(1000);
        homepage.ClickOnTheRowAndPage();
        Thread.sleep(1000);
        homepage.SelectTheRowAndPage();
    }

    @Test
    public void CLickNewTicketTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheNewTicket();

    }
    @Test
    public void SeeTheNewTicketTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheNewTicket();
        Thread.sleep(1000);
        homepage.ClickSeeTheNewT();
    }
    @Test
    public void AnswerTheNewTicketTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheNewTicket();
        Thread.sleep(1000);
        homepage.ClickSeeTheNewT();
        Thread.sleep(1000);
        homepage.ClickOnTheAnswerNewTicket();
        Thread.sleep(1000);
        homepage.ClickOnTheAnswerNewTicketDescription();
        Thread.sleep(1000);
        homepage.SelectTheNumberAnsNewTDescription();
        Thread.sleep(1000);
        homepage.ClickOnTheAddAnswerNewticket();
    }
    @Test
    public void SeeTheNewTicketDetailsTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheNewTicket();
        Thread.sleep(1000);
        homepage.ClickSeeTheNewT();
        Thread.sleep(1000);
        homepage.ClickOnTheSeeNewticketDetails();
    }
    @Test
    public void SeeTheNewTicketActorsTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheNewTicket();
        Thread.sleep(1000);
        homepage.ClickSeeTheNewT();
        Thread.sleep(1000);
        homepage.ClickTheSeeNewTicketActors();

    }
    @Test
    public void SeeTheServiceLevelOfTheNewTicketTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheNewTicket();
        Thread.sleep(1000);
        homepage.ClickSeeTheNewT();
        Thread.sleep(1000);
        homepage.ClickOnTheSeeServiceLevelOfNewTicket();
    }
    @Test
    public void SeeTheLinkedTicketOfTheNewTicketTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheNewTicket();
        Thread.sleep(1000);
        homepage.ClickSeeTheNewT();
        Thread.sleep(1000);
        homepage.ClickOnTheSeeLinkedTicketOfNewTicket();
    }
    @Test
    public void SetTheTimeLineFilterforNewTicketTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheNewTicket();
        Thread.sleep(1000);
        homepage.ClickSeeTheNewT();
        Thread.sleep(1000);
        homepage.ClickOnTheTimelinefilterOfNewTicket();
        Thread.sleep(1000);
        homepage.SelectTheTimelinefilterOfNewTicket();
        Thread.sleep(2000);
        homepage.SelectTheTimelinefilterOfNewTicket();
        Thread.sleep(1000);
        homepage.ClickOnTheTimelinefilterOfNewTicket();
    }
    @Test
    public void SeeTheStatisticsOfNewTicketTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheNewTicket();
        Thread.sleep(1000);
        homepage.ClickSeeTheNewT();
        Thread.sleep(1000);
        homepage.ClickOnTheStatiSticsOfNewTicket();
    }
    @Test
    public void SeeTheApprovalOfNewTicketTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheNewTicket();
        Thread.sleep(1000);
        homepage.ClickSeeTheNewT();
        Thread.sleep(1000);
        homepage.ClickOnTheApprovalOfNewTicket();
    }
    @Test
    public void SeeTheKnowledgeBaseOfNewTicketTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheNewTicket();
        Thread.sleep(1000);
        homepage.ClickSeeTheNewT();
        Thread.sleep(1000);
        homepage.ClickOnTheKnowledgeBaseOfNewTicket();
    }
    @Test
    public void SeeTheItemOfNewTicketTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheNewTicket();
        Thread.sleep(1000);
        homepage.ClickSeeTheNewT();
        Thread.sleep(1000);
        homepage.ClickOnTheItemOfNewTicket();
    }
    @Test
    public void SeeTheAllDetailsOfNewTicketTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheNewTicket();
        Thread.sleep(1000);
        homepage.ClickSeeTheNewT();
        Thread.sleep(1000);
        homepage.ClickOnTheAllOfNewTicket();
    }
    @Test
    public void SearchTheNewTicketTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheNewTicket();
        Thread.sleep(1000);
        homepage.ClickOnTheSearchTheNewTicket();
        Thread.sleep(1000);
        homepage.ClickOnTheSearchTheNewTicketStatus();
        Thread.sleep(1000);
        homepage.SelectTheSearchTheNewTicketStatus();
        Thread.sleep(1000);
        homepage.AgainClickOnTheSearchTheNewTicketStatus();
    }
    @Test
    public void SeeListTheNewTicketTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheNewTicket();
        Thread.sleep(1000);
        homepage.ClickOnListOfTheNewTicket();
        Thread.sleep(2000);
        homepage.ClickOnTheCloseThePanelOfTheNewTicket();

    }
    @Test
    public void AddRuleOfTheTheNewTicketTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheNewTicket();
        Thread.sleep(1000);
        homepage.ClickOnTheAddRuleOfTheNewTicket();
        Thread.sleep(1000);
        homepage.ClickOnTheSelectRuleOfTheNewTicket();
        Thread.sleep(2000);
        homepage.SelectTheRuleOfTheNewTicket();
        Thread.sleep(1000);
        homepage.AgainClickOnTheSearchTheNewTicketStatus();
    }
    @Test
    public void DeleteTheRuleOfTheTheNewTicketTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheNewTicket();
        Thread.sleep(1000);
        homepage.ClickOnTheAddRuleOfTheNewTicket();
        Thread.sleep(1000);
        homepage.ClickOnTheSelectRuleOfTheNewTicket();
        Thread.sleep(2000);
        homepage.SelectTheRuleOfTheNewTicket();
        Thread.sleep(1000);
        homepage.DeleteTheRuleOfTheNewTicket();
    }
    @Test
    public void AddTheGlobalRuleOfTheTheNewTicketTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheNewTicket();
        Thread.sleep(1000);
        homepage.ClickOnTheAddGlobalRule();
        Thread.sleep(1000);
        homepage.ClickOnTheSelectAddGlobalRuleOfTheNewTicket();
        Thread.sleep(2000);
        homepage.SelectTheAddGlobalRuleOfTheNewTicket();
        Thread.sleep(1000);
        homepage.AgainClickOnTheSearchTheNewTicketStatus();
    }
    @Test
    public void DeleteTheGlobalRuleOfTheTheNewTicketTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheNewTicket();
        Thread.sleep(1000);
        homepage.ClickOnTheAddGlobalRule();
        Thread.sleep(1000);
        homepage.ClickOnTheSelectAddGlobalRuleOfTheNewTicket();
        Thread.sleep(2000);
        homepage.SelectTheAddGlobalRuleOfTheNewTicket();
        Thread.sleep(2000);
        homepage.DeleteTheGlobalRuleOfTheNewTicket();
    }
    @Test
    public void AddGroupOfTheTheNewTicketTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheNewTicket();
        Thread.sleep(1000);
        homepage.AddGroupOfTheNewTicket();
        Thread.sleep(1000);
        homepage.ClickOnSelectGroupOfTheNewTicket();
        Thread.sleep(2000);
        homepage.SelectTheGroupOfTheNewTicket();
        Thread.sleep(2000);
        homepage.AgainClickOnTheSearchTheNewTicketStatus();
    }
    @Test
    public void SaveTheCurrentSearchOfTheTheNewTicketTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheNewTicket();
        Thread.sleep(1000);
        homepage.SaveTheCurrentSearchOfTheNewTicket();
        Thread.sleep(2000);
        homepage.EnterNameSaveTheCurrentSearchOfOfTheNewTicket("Test2");
        Thread.sleep(1000);
        homepage.AddTheCurrentSearchOfOfTheNewTicket();
    }
    @Test
    public void ClickOnTheBlankOfTheNewTicketTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheNewTicket();
        Thread.sleep(2000);
        homepage.ClickOnBlankOfTheNewTicket();
    }
    @Test
    public void SeeShowAsMapOfTheNewTicketTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheNewTicket();
        Thread.sleep(2000);
        homepage.ShowAsMapOfTheNewTicket();
        Thread.sleep(2000);
        homepage.ShowAsMapOfTheNewTicket();
    }
    @Test
    public void SeeShowTheTrasbinOfTheNewTicketTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheNewTicket();
        Thread.sleep(2000);
        homepage.ShowTheTrasbinOfTheNewTicket();
        Thread.sleep(2000);
        homepage.ShowTheTrasbinOfTheNewTicket();
    }
    @Test
    public void SeeShowTheToggleSearchFilterOfTheNewTicketTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheNewTicket();
        Thread.sleep(2000);
        homepage.ShowTheToggleSearchFilterOfTheNewTicket();
        Thread.sleep(2000);
        homepage.ShowTheToggleSearchFilterOfTheNewTicket();
    }
    @Test
    public void ChangeTheRowandPageOfTheNewTicketTest() throws IOException, InterruptedException {
        homepage homepage = new homepage(driver);
        homepage.enterUsername("Helpion");
        homepage.enterPassword("Helpion@24#");
        homepage.clickLogin();
        Thread.sleep(200);
        homepage.clickonTheHome();
        Thread.sleep(1000);
        homepage.ClickOnTheNewTicket();
        Thread.sleep(2000);
        homepage.ClickOnChangeRownadPageOfNewTicket();
        Thread.sleep(1000);
        homepage.SelectTheRownadPageOfNewTicket();
    }

    @AfterMethod
    public void teardown() {
        driver.quit();
    }




































}
