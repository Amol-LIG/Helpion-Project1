package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ticketselfservice2 {


    private WebDriver driver;
    private WebDriverWait wait;

    // Define locators
    private By usernameField = By.xpath("(//input[@class='form-control'])[1]");
    private By passwordField = By.xpath("(//input[@class='form-control'])[2]");
    private By Login = By.xpath("//button[@class='btn btn-primary w-100']");
    private By ClickHome =By.xpath("//span[text()='Home']");
    //ProcessingTicket
    private By ClickPendingTicket =By.xpath("(//span[normalize-space()='Pending'])[1]");
    private By ClickBlankInPendingTicket =By.xpath("(//a[@aria-label='Blank'])[1]");

    private By SeePendingTicket =By.xpath("(//a[normalize-space()='BA TEst'])[1]");
    private By ClickSeeTicketDetailsInPendingTicket =By.xpath("(//span[normalize-space()='Ticket'])[1]");
    private By SeeActorsInPendingTicket =By.xpath("(//span[normalize-space()='Actors'])[1]");
    private By SeeServiceLevelsInPendingTicket =By.xpath("(//span[normalize-space()='Service levels'])[1]");
    private By SeeLinkedTicketPendingTicket =By.xpath("(//button[@data-bs-target='#linked_tickets'])[1]");
    private By ClickAnswerPendingTicket =By.xpath("(//button[contains(@class,'btn btn-primary answer-action mb-2')])[1]");
    private By ClickAnswerDescriptionofPendingTicket =By.xpath("(//div[@class='tox-sidebar-wrap'])[1]");
    private By SelectNumberDescriptionOfAnswerInPendingTicket =By.xpath("(//*[name()='svg'])[10]");
    private By ClickAddOfAnswerinPendingTicket =By.xpath("(//button[@name='add'])[1]");
    private By ClickOnTimeFilterOfPendingTicket =By.xpath("(//i[@class='ti ti-filter'])[1]");
    private By SelectTimeLineFilterOfPendingTicket =By.xpath("(//input[@id='timeline-filter-documents'])[1]");
    private By ClickOnStatisticsinPendingTicket =By.xpath("(//a[normalize-space()='Statistics'])[1]");
    private By ClickOnApprovalInPendingTicket =By.xpath("(//a[@title='Approvals 1'])[1]");
    private By ClickOnKnowledgeBaseInPendingTicket =By.xpath("(//a[normalize-space()='Knowledge base'])[1]");
    private By ClickOnItemInPendingTicket =By.xpath("(//a[normalize-space()='Items'])[1]");
    private By ClickOnAllInPendingTicket =By.xpath("(//a[normalize-space()='All'])[1]");
    private By ClickSearchNewTicketInPendingTicket =By.xpath("(//a[@title='Search'])[1]");
    private By ClickSelectTheSearchNewTicketInPendingTicket =By.xpath("(//span[@role='presentation'])[6]");
    private By SelectSearchNewTicketInPendingTicket =By.xpath("(//li[@role='option'])[1]");
    private By AgainClickSearchNewTicketInPendingTicket =By.xpath("(//button[@name='search'])[1]");
    private By ClickOnListInPendingTicket =By.xpath("(//a[@title='Lists'])[1]");
    private By ClosePanelInPendingTicket =By.xpath("(//button[@class='btn btn-sm btn-icon btn-ghost-secondary ms-1 close-saved-searches-panel'])[1]");
    private By AddRuleInPendingTicket =By.xpath("(//button[@class='btn btn-sm btn-outline-secondary me-1'])[1]");
    private By ClickRuleStatusInPendingTicket =By.xpath("(//span[@role='presentation'])[4]");
    private By SelectRuleStatusInPendingTicket =By.xpath("(//li[@role='option'])[6]");
    private By DeleteRuleInPendingTicket =By.xpath("(//button[@class='btn btn-sm btn-icon btn-ghost-secondary remove-search-criteria'])[1]");
    private By AddGlobalRuleInPendingTicket =By.xpath("(//button[@class='btn btn-sm btn-outline-secondary me-1'])[2]");
    private By ClickGlobalRuleStatusInPendingTicket =By.xpath("(//span[@role='presentation'])[4]");
    private By SelectGlobalRuleStatusInPendingTicket =By.xpath("(//li[@role='option'])[6]");
    private By DeleteGlobalRuleInPendingTicket =By.xpath("(//i[@title='Delete a global rule'])[1]");
    private By AddGroupInPendingTicket =By.xpath("(//button[@class='btn btn-sm btn-outline-secondary me-1'])[3]");
    private By ClickGroupStatusInPendingTicket =By.xpath("(//span[@class='select2-selection__rendered'])[9]");
    private By SelectGroupInPendingTicket =By.xpath("(//li[@role='option'])[6]");
    private By DeleteGroupInPendingTicket =By.xpath("(//button[@class='btn btn-sm btn-icon btn-ghost-secondary remove-search-criteria'])[1]");
    private By ClickSaveCurrentSearchInPendingTicket =By.xpath("(//a[@title='Save current search'])[1]");
    private By EnterNameOfSaveCurrentSearchInPendingTicket =By.xpath("(//input[@name='name'])[1]");
    private By ClickAddSaveCurrenySearchInPendingTicket =By.xpath("(//button[@name='add'])[1]");
    private By ClickShowAsMapInPendingTicket =By.xpath("(//input[@class='form-check-input ms-0 me-1 mt-0'])[1]");
    private By ClickShowAsTrasBinInPendingTicket =By.xpath("(//input[@class='form-check-input ms-0 me-1 mt-0'])[2]");
    private By ClickShowToggleSearchInPendingTicket =By.xpath("(//input[@class='form-check-input ms-0 me-1 mt-0 fold-search'])[1]");
    private By ClickRowAndPageOfPendingTicket =By.xpath("(//select[@class='form-select form-select-sm mx-1 d-inline-block w-auto search-limit-dropdown'])[1]");
    private By SelectRowandPageOfPendingTicket =By.xpath("(//option[@value='5'])[2]");
    //SolvedTicket
    private By ClickSolvedTicket =By.xpath("(//span[normalize-space()='Solved'])[1]");
    private By ClickBlankInSolvedTicket =By.xpath("(//a[@aria-label='Blank'])[1]");

    private By SeeSolvedTicket =By.xpath("(//a[normalize-space()='BA TEst'])[1]");
    private By ClickSeeTicketDetailsInSolvedTicket =By.xpath("(//span[normalize-space()='Ticket'])[1]");
    private By SeeActorsInSolvedTicket =By.xpath("(//button[@data-bs-target='#actors'])[1]");
    private By SeeServiceLevelsInSolvedTicket =By.xpath("(//span[normalize-space()='Service levels'])[1]");
    private By SeeLinkedTicketSolvedTicket =By.xpath("(//button[@data-bs-target='#linked_tickets'])[1]");
    private By ClickAnswerSolvedTicket =By.xpath("(//button[contains(@class,'btn btn-primary answer-action mb-2')])[1]");
    private By ClickAnswerDescriptionofSolvedTicket =By.xpath("(//div[@class='tox-sidebar-wrap'])[1]");
    private By SelectNumberDescriptionOfAnswerInSolvedTicket =By.xpath("(//*[name()='svg'])[10]");
    private By ClickAddOfAnswerinSolvedTicket =By.xpath("(//button[@name='add'])[1]");
    private By ClickOnTimeFilterOfSolvedTicket =By.xpath("(//i[@class='ti ti-filter'])[1]");
    private By SelectTimeLineFilterOfSolvedTicket =By.xpath("(//input[@id='timeline-filter-documents'])[1]");
    private By ClickOnStatisticsinSolvedTicket =By.xpath("(//a[normalize-space()='Statistics'])[1]");
    private By ClickOnApprovalInSolvedTicket =By.xpath("(//a[@title='Approvals 1'])[1]");
    private By ClickOnKnowledgeBaseInSolvedTicket =By.xpath("(//a[normalize-space()='Knowledge base'])[1]");
    private By ClickOnItemInSolvedTicket =By.xpath("(//a[normalize-space()='Items'])[1]");
    private By ClickOnAllInSolvedTicket =By.xpath("(//a[normalize-space()='All'])[1]");
    private By ClickSearchNewTicketInSolvedTicket =By.xpath("(//a[@title='Search'])[1]");
    private By ClickSelectTheSearchNewTicketInSolvedTicket =By.xpath("(//span[@role='presentation'])[6]");
    private By SelectSearchNewTicketInSolvedTicket =By.xpath("(//li[@role='option'])[1]");
    private By AgainClickSearchNewTicketInSolvedTicket =By.xpath("(//button[@name='search'])[1]");
    private By ClickOnListInSolvedTicket =By.xpath("(//a[@title='Lists'])[1]");
    private By ClosePanelInSolvedTicket =By.xpath("(//button[@class='btn btn-sm btn-icon btn-ghost-secondary ms-1 close-saved-searches-panel'])[1]");
    private By AddRuleInSolvedTicket =By.xpath("(//button[@class='btn btn-sm btn-outline-secondary me-1'])[1]");
    private By ClickRuleStatusInSolvedTicket =By.xpath("(//span[@role='presentation'])[4]");
    private By SelectRuleStatusInSolvedTicket =By.xpath("(//li[@role='option'])[6]");
    private By DeleteRuleInSolvedTicket =By.xpath("(//button[@class='btn btn-sm btn-icon btn-ghost-secondary remove-search-criteria'])[1]");
    private By AddGlobalRuleInSolvedTicket =By.xpath("(//button[@class='btn btn-sm btn-outline-secondary me-1'])[2]");
    private By ClickGlobalRuleStatusInSolvedTicket =By.xpath("(//span[@role='presentation'])[4]");
    private By SelectGlobalRuleStatusInSolvedTicket =By.xpath("(//li[@role='option'])[6]");
    private By DeleteGlobalRuleInSolvedTicket =By.xpath("(//i[@title='Delete a global rule'])[1]");
    private By AddGroupInSolvedTicket =By.xpath("(//button[@class='btn btn-sm btn-outline-secondary me-1'])[3]");
    private By ClickGroupStatusInSolvedTicket =By.xpath("(//span[@class='select2-selection__rendered'])[9]");
    private By SelectGroupInSolvedTicket =By.xpath("(//li[@role='option'])[6]");
    private By DeleteGroupInSolvedTicket =By.xpath("(//button[@class='btn btn-sm btn-icon btn-ghost-secondary remove-search-criteria'])[1]");
    private By ClickSaveCurrentSearchInSolvedTicket =By.xpath("(//a[@title='Save current search'])[1]");
    private By EnterNameOfSaveCurrentSearchInSolvedTicket =By.xpath("(//input[@name='name'])[1]");
    private By ClickAddSaveCurrenySearchInSolvedTicket =By.xpath("(//button[@name='add'])[1]");
    private By ClickShowAsMapInSolvedTicket =By.xpath("(//input[@class='form-check-input ms-0 me-1 mt-0'])[1]");
    private By ClickShowAsTrasBinInSolvedTicket =By.xpath("(//input[@class='form-check-input ms-0 me-1 mt-0'])[2]");
    private By ClickShowToggleSearchInSolvedTicket =By.xpath("(//input[@class='form-check-input ms-0 me-1 mt-0 fold-search'])[1]");
    private By ClickRowAndPageOfSolvedTicket =By.xpath("(//select[@class='form-select form-select-sm mx-1 d-inline-block w-auto search-limit-dropdown'])[1]");
    private By SelectRowandPageOfSolvedTicket =By.xpath("(//option[@value='5'])[2]");















    // Constructor to initialize driver
    public ticketselfservice2(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void enterUsername(String username) {
        WebElement userField = wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField));
        userField.sendKeys(username);
    }
    public void enterPassword(String password) {
        WebElement passField = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField));
        passField.sendKeys(password);
    }
    public void clickLogin() {
        WebElement loginclick = wait.until(ExpectedConditions.visibilityOfElementLocated(Login));
        loginclick.click();
    }
    public void clickonTheHome() {
        WebElement HOME = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickHome));
        HOME.click();
    }
    public void clickonThePendingTicket() {
        WebElement PENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickPendingTicket));
        PENDINGTICKET.click();
    }
    public void SeeThePendingTicket() {
        WebElement SEEPENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SeePendingTicket));
        SEEPENDINGTICKET.click();
    }
    public void SeeTTheTicketDetailInPendingTicket() {
        WebElement  SEETICKETDETAILSINPENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSeeTicketDetailsInPendingTicket));
        SEETICKETDETAILSINPENDINGTICKET.click();
    }
    public void SeeTheActorsInPendingTicket() {
        WebElement  SEEACTORSINPENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SeeActorsInPendingTicket));
        SEEACTORSINPENDINGTICKET.click();
    }
    public void SeeTheServiceLevelsInPendingTicket() {
        WebElement  SEESERVICELEVELINPENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SeeServiceLevelsInPendingTicket));
        SEESERVICELEVELINPENDINGTICKET.click();
    }
    public void SeeTheLinkedTicketInPendingTicket() {
        WebElement  SEELINKEDTICKETINPENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SeeLinkedTicketPendingTicket));
        SEELINKEDTICKETINPENDINGTICKET.click();
    }
    public void ClickAnswerInPendingTicket() {
        WebElement  CLICKANSWERINPENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAnswerPendingTicket));
        CLICKANSWERINPENDINGTICKET.click();
    }
    public void ClickAnswerDescriptionofPendingTicket()
    {
        WebElement  ANSWERDESCRIPTIONINPENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAnswerDescriptionofPendingTicket));
        ANSWERDESCRIPTIONINPENDINGTICKET.click();
    }
    public void SelectNumberDescriptionOfAnswerInPendingTicket()
    {
        WebElement  NUMBERDESCRIPTIONOFANSWERINPENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectNumberDescriptionOfAnswerInPendingTicket));
        NUMBERDESCRIPTIONOFANSWERINPENDINGTICKET.click();
    }
    public void ClickAddOfAnswerinPendingTicket()
    {
        WebElement  ADDOFANSWERINPENDINGICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAddOfAnswerinPendingTicket));
        ADDOFANSWERINPENDINGICKET.click();
    }
    public void ClickOnTheBlankInPendingTicket() {
        WebElement  CLICKONBLANKPENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickBlankInPendingTicket));
        CLICKONBLANKPENDINGTICKET.click();
    }
    public void ClickOnTimeLineFilterinPendingTicket()
    {
        WebElement  CLICKTIMELINEFILTERINPENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnTimeFilterOfPendingTicket));
        CLICKTIMELINEFILTERINPENDINGTICKET.click();
    }
    public void SelectTheTimeLineFilterinPendingTicket()
    {
        WebElement  SELECTTIMEFILTERINPENDINGICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectTimeLineFilterOfPendingTicket));
        SELECTTIMEFILTERINPENDINGICKET.click();
    }
    public void ClickOnTheStatisticsInPendingTicket()
    {
        WebElement  CLICKSTATISTICSINPENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnStatisticsinPendingTicket));
        CLICKSTATISTICSINPENDINGTICKET.click();
    }
    public void ClickOnTheApprovalInPendingTicket()
    {
        WebElement  CLICKAPPROVALINPENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnApprovalInPendingTicket));
        CLICKAPPROVALINPENDINGTICKET.click();
    }
    public void ClickOnTheKnowledgeBaseInPendingTicket()
    {
        WebElement  CLICKKNOWLEDGEBASEINPENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnKnowledgeBaseInPendingTicket));
        CLICKKNOWLEDGEBASEINPENDINGTICKET.click();
    }
    public void ClickOnTheItemInPendingTicket()
    {
        WebElement  CLICKITEMINPENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnItemInPendingTicket));
        CLICKITEMINPENDINGTICKET.click();
    }
    public void ClickOnTheAllInPendingTicket()
    {
        WebElement  CLICKALLINPENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnAllInPendingTicket));
        CLICKALLINPENDINGTICKET.click();
    }
    public void ClickOnTheSearchNewTicketinPendingTicket() {
        WebElement  CLICKSEARCHNEWTICKETINPENDINGTICKET = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSearchNewTicketInPendingTicket));
        CLICKSEARCHNEWTICKETINPENDINGTICKET.click();
    }

    public void  ClickOnTheSelectTheSearchNewTicketInPendingTicket() {
        WebElement  CLICKSELECTSEARCHNEWINPENDINGTICKT= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSelectTheSearchNewTicketInPendingTicket));
        CLICKSELECTSEARCHNEWINPENDINGTICKT.click();
    }
    public void  SelectTheeSearchNewTicketInPendingTicket() {
        WebElement  SELECTTHEESEARCHNEWTICKETINPENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectSearchNewTicketInPendingTicket));
        SELECTTHEESEARCHNEWTICKETINPENDINGTICKET.click();
    }
    public void AgainClickOnTheSearchNewTicketInPendingTicket () {
        WebElement  AGAINCLICKONTHESEARCHNEWTICKETINPENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(AgainClickSearchNewTicketInPendingTicket));
        AGAINCLICKONTHESEARCHNEWTICKETINPENDINGTICKET.click();
    }
    public void  ClickOnTheListInPendingTicket() {
        WebElement  CLICKLISTINPENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnListInPendingTicket));
        CLICKLISTINPENDINGTICKET.click();
    }
    public void  ClickOnClosePanelInPendingTicket() {
        WebElement  CLOSEPANELINPENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClosePanelInPendingTicket));
        CLOSEPANELINPENDINGTICKET.click();
    }
    public void  ClickOnAddRuleInPendingTicket() {
        WebElement  ADDRULEINPENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(AddRuleInPendingTicket));
        ADDRULEINPENDINGTICKET.click();
    }
    public void  ClickOnTheRuleStatusInPendingTicket() {
        WebElement  CLICKRULESTATUSINPENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickRuleStatusInPendingTicket));
        CLICKRULESTATUSINPENDINGTICKET.click();
    }
    public void SelectRuleStatusInPendingTicket () {
        WebElement  SELECTRULESTATUSINPENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectRuleStatusInPendingTicket));
        SELECTRULESTATUSINPENDINGTICKET.click();
    }
    public void DeleteTheRuleInPendingTicket () {
        WebElement  DELETERULEINPENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(DeleteRuleInPendingTicket));
        DELETERULEINPENDINGTICKET.click();
    }
    public void AddTheGlobalTheRuleInPendingTicket () {
        WebElement  ADDGLOBALRULEINPENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(AddGlobalRuleInPendingTicket));
        ADDGLOBALRULEINPENDINGTICKET.click();
    }
    public void ClickTheGlobalTheRuleStatusInPendingTicket () {
        WebElement  CLICKGLOBALRULESTATUSINPENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickGlobalRuleStatusInPendingTicket));
        CLICKGLOBALRULESTATUSINPENDINGTICKET.click();
    }
    public void SelectTheGlobalTheRuleStatusInPendingTicket () {
        WebElement  SELECTGLOBALRULESTATUSINPENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectGlobalRuleStatusInPendingTicket));
        SELECTGLOBALRULESTATUSINPENDINGTICKET.click();
    }
    public void DeleteTheGlobalTheRuleInPendingTicket () {
        WebElement  DELETEGLOBALRULESTATUSINPENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(DeleteGlobalRuleInPendingTicket));
        DELETEGLOBALRULESTATUSINPENDINGTICKET.click();
    }
    public void AddTheGroupInPendingTicket() {
        WebElement  ADDGROUPINPENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(AddGroupInPendingTicket));
        ADDGROUPINPENDINGTICKET.click();
    }
    public void ClickOnTheGroupStatusInPendingTicket () {
        WebElement  CLICKONTHEGROUPSTATUSINPENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickGroupStatusInPendingTicket));
        CLICKONTHEGROUPSTATUSINPENDINGTICKET.click();
    }
    public void SelectTheGroupStatusInPendingTicket () {
        WebElement  SELECTTHEGROUPSTATUSINPENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectGroupInPendingTicket));
        SELECTTHEGROUPSTATUSINPENDINGTICKET.click();
    }
    public void DeleteTheGroupInPendingTicket () {
        WebElement  DELETETHEGROUPINPENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(DeleteGroupInPendingTicket));
        DELETETHEGROUPINPENDINGTICKET.click();
    }
    public void  ClickOnTheSaveCurrentSearchInPendingTicket () {
        WebElement  CLICKAVECURRENTSEARCHINPENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSaveCurrentSearchInPendingTicket));
        CLICKAVECURRENTSEARCHINPENDINGTICKET.click();
    }
    public void  EnterTheNameOfSaveCurrentSearchInPendingTicket (String EnterNSaveCurrentSearchInPendingTicket) {
        WebElement  ENTERNAMEOFSAVECURRENTSEARCHINPENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterNameOfSaveCurrentSearchInPendingTicket));
        ENTERNAMEOFSAVECURRENTSEARCHINPENDINGTICKET.sendKeys(EnterNSaveCurrentSearchInPendingTicket);
    }
    public void  ClickOnTheAddSaveCurrentSearchInPendingTicket () {
        WebElement  ADDSAVECURRENTSEARCHINPENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAddSaveCurrenySearchInPendingTicket));
        ADDSAVECURRENTSEARCHINPENDINGTICKET.click();
    }
    public void ClickOnTheShowAsMapInPendingTicket() {
        WebElement  CLICKSHOWASMAPINPENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickShowAsMapInPendingTicket));
        CLICKSHOWASMAPINPENDINGTICKET.click();
    }
    public void ClickOnTheTrasBinInPendingTicket() {
        WebElement  CLICKSHOWTRASBININPENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickShowAsTrasBinInPendingTicket));
        CLICKSHOWTRASBININPENDINGTICKET.click();
    }
    public void ClickOnTheShowToggleSearchInPendingTicket() {
        WebElement  CLICKSHOWTOGGLESEARCHINPENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickShowToggleSearchInPendingTicket));
        CLICKSHOWTOGGLESEARCHINPENDINGTICKET.click();
    }
    public void ClickOnTheRowandPageInPendingTicket() {
        WebElement  CLICKROWANDPAGEINPENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickRowAndPageOfPendingTicket));
        CLICKROWANDPAGEINPENDINGTICKET.click();
    }
    public void SelectTheRowandPageInPendingTicket() {
        WebElement  SELECTROWANDPAGEINPENDINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectRowandPageOfPendingTicket));
        SELECTROWANDPAGEINPENDINGTICKET.click();
    }
    public void clickonTheSolvedTicket() {
        WebElement SOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSolvedTicket));
        SOLVEDTICKET.click();
    }
    public void SeeTheSolvedTicket() {
        WebElement SEESOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SeeSolvedTicket));
        SEESOLVEDTICKET.click();
    }
    public void ClickOnTheBlankInSolvedTicket() {
        WebElement  CLICKONBLANKSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickBlankInSolvedTicket));
        CLICKONBLANKSOLVEDTICKET.click();
    }
    public void SeeTheTicketDetailInSolvedTicket() {
        WebElement  SEETICKETDETAILSINSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSeeTicketDetailsInSolvedTicket));
        SEETICKETDETAILSINSOLVEDTICKET.click();
    }
    public void SeeTheActorsInSolvedTicket() {
        WebElement  SEEACTORSINSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SeeActorsInSolvedTicket));
        SEEACTORSINSOLVEDTICKET.click();
    }
    public void SeeTheServiceLevelsInSolvedTicket() {
        WebElement  SEESERVICELEVELINSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SeeServiceLevelsInSolvedTicket));
        SEESERVICELEVELINSOLVEDTICKET.click();
    }
    public void SeeTheLinkedTicketInSolvedTicket() {
        WebElement  SEELINKEDTICKETINSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SeeLinkedTicketSolvedTicket));
        SEELINKEDTICKETINSOLVEDTICKET.click();
    }
    public void ClickAnswerInSolvedTicket() {
        WebElement  CLICKANSWERINSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAnswerSolvedTicket));
        CLICKANSWERINSOLVEDTICKET.click();
    }
    public void ClickAnswerDescriptionofSolvedTicket()
    {
        WebElement  ANSWERDESCRIPTIONINSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAnswerDescriptionofSolvedTicket));
        ANSWERDESCRIPTIONINSOLVEDTICKET.click();
    }
    public void SelectNumberDescriptionOfAnswerInSolvedTicket()
    {
        WebElement  NUMBERDESCRIPTIONOFANSWERINSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectNumberDescriptionOfAnswerInSolvedTicket));
        NUMBERDESCRIPTIONOFANSWERINSOLVEDTICKET.click();
    }
    public void ClickAddOfAnswerinSolvedTicket()
    {
        WebElement  ADDOFANSWERINSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAddOfAnswerinSolvedTicket));
        ADDOFANSWERINSOLVEDTICKET.click();
    }
    public void ClickOnTimeLineFilterinSolvedTicket()
    {
        WebElement  CLICKTIMELINEFILTERINSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnTimeFilterOfSolvedTicket));
        CLICKTIMELINEFILTERINSOLVEDTICKET.click();
    }
    public void SelectTheTimeLineFilterinSolvedTicket()
    {
        WebElement  SELECTTIMEFILTERINSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectTimeLineFilterOfSolvedTicket));
        SELECTTIMEFILTERINSOLVEDTICKET.click();
    }
    public void ClickOnTheStatisticsInSolvedTicket()
    {
        WebElement  CLICKSTATISTICSINSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnStatisticsinSolvedTicket));
        CLICKSTATISTICSINSOLVEDTICKET.click();
    }
    public void ClickOnTheApprovalInSolvedTicket()
    {
        WebElement  CLICKAPPROVALINSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnApprovalInSolvedTicket));
        CLICKAPPROVALINSOLVEDTICKET.click();
    }
    public void ClickOnTheKnowledgeBaseInSolvedTicket()
    {
        WebElement  CLICKKNOWLEDGEBASEINSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnKnowledgeBaseInSolvedTicket));
        CLICKKNOWLEDGEBASEINSOLVEDTICKET.click();
    }
    public void ClickOnTheItemInSolvedTicket()
    {
        WebElement  CLICKITEMINSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnItemInSolvedTicket));
        CLICKITEMINSOLVEDTICKET.click();
    }
    public void ClickOnTheAllInSolvedTicket()
    {
        WebElement  CLICKALLINSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnAllInSolvedTicket));
        CLICKALLINSOLVEDTICKET.click();
    }
    public void ClickOnTheSearchNewTicketinSolvedTicket() {
        WebElement  CLICKSEARCHNEWTICKETINSOLVEDTICKET = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSearchNewTicketInSolvedTicket));
        CLICKSEARCHNEWTICKETINSOLVEDTICKET.click();
    }

    public void  ClickOnTheSelectTheSearchNewTicketInSolvedTicket() {
        WebElement  CLICKSELECTSEARCHNEWINSOLVEDTICKT= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSelectTheSearchNewTicketInSolvedTicket));
        CLICKSELECTSEARCHNEWINSOLVEDTICKT.click();
    }
    public void  SelectTheeSearchNewTicketInSolvedTicket() {
        WebElement  SELECTTHEESEARCHNEWTICKETINSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectSearchNewTicketInSolvedTicket));
        SELECTTHEESEARCHNEWTICKETINSOLVEDTICKET.click();
    }
    public void AgainClickOnTheSearchNewTicketInSolvedTicket () {
        WebElement  AGAINCLICKONTHESEARCHNEWTICKETINSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(AgainClickSearchNewTicketInSolvedTicket));
        AGAINCLICKONTHESEARCHNEWTICKETINSOLVEDTICKET.click();
    }
    public void  ClickOnTheListInSolvedTicket() {
        WebElement  CLICKLISTINSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnListInSolvedTicket));
        CLICKLISTINSOLVEDTICKET.click();
    }
    public void  ClickOnClosePanelInSolvedTicket() {
        WebElement  CLOSEPANELINSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClosePanelInSolvedTicket));
        CLOSEPANELINSOLVEDTICKET.click();
    }
    public void  ClickOnAddRuleInSolvedTicket() {
        WebElement  ADDRULEINSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(AddRuleInSolvedTicket));
        ADDRULEINSOLVEDTICKET.click();
    }
    public void  ClickOnTheRuleStatusInSolvedTicket() {
        WebElement  CLICKRULESTATUSINSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickRuleStatusInSolvedTicket));
        CLICKRULESTATUSINSOLVEDTICKET.click();
    }
    public void SelectRuleStatusInSolvedTicket () {
        WebElement  SELECTRULESTATUSINSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectRuleStatusInSolvedTicket));
        SELECTRULESTATUSINSOLVEDTICKET.click();
    }
    public void DeleteTheRuleInSolvedTicket () {
        WebElement  DELETERULEINSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(DeleteRuleInSolvedTicket));
        DELETERULEINSOLVEDTICKET.click();
    }
    public void AddTheGlobalTheRuleInSolvedTicket () {
        WebElement  ADDGLOBALRULEINSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(AddGlobalRuleInSolvedTicket));
        ADDGLOBALRULEINSOLVEDTICKET.click();
    }
    public void ClickTheGlobalTheRuleStatusInSolvedTicket () {
        WebElement  CLICKGLOBALRULESTATUSINSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickGlobalRuleStatusInSolvedTicket));
        CLICKGLOBALRULESTATUSINSOLVEDTICKET.click();
    }
    public void SelectTheGlobalTheRuleStatusInSolvedTicket () {
        WebElement  SELECTGLOBALRULESTATUSINSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectGlobalRuleStatusInSolvedTicket));
        SELECTGLOBALRULESTATUSINSOLVEDTICKET.click();
    }
    public void DeleteTheGlobalTheRuleInSolvedTicket () {
        WebElement  DELETEGLOBALRULESTATUSINSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(DeleteGlobalRuleInSolvedTicket));
        DELETEGLOBALRULESTATUSINSOLVEDTICKET.click();
    }
    public void AddTheGroupInSolvedTicket() {
        WebElement  ADDGROUPINSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(AddGroupInSolvedTicket));
        ADDGROUPINSOLVEDTICKET.click();
    }
    public void ClickOnTheGroupStatusInSolvedTicket () {
        WebElement  CLICKONTHEGROUPSTATUSINSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickGroupStatusInSolvedTicket));
        CLICKONTHEGROUPSTATUSINSOLVEDTICKET.click();
    }
    public void SelectTheGroupStatusInSolvedTicket () {
        WebElement  SELECTTHEGROUPSTATUSINSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectGroupInSolvedTicket));
        SELECTTHEGROUPSTATUSINSOLVEDTICKET.click();
    }
    public void DeleteTheGroupInSolvedTicket () {
        WebElement  DELETETHEGROUPINSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(DeleteGroupInSolvedTicket));
        DELETETHEGROUPINSOLVEDTICKET.click();
    }
    public void  ClickOnTheSaveCurrentSearchInSolvedTicket () {
        WebElement  CLICKAVECURRENTSEARCHINSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSaveCurrentSearchInSolvedTicket));
        CLICKAVECURRENTSEARCHINSOLVEDTICKET.click();
    }
    public void  EnterTheNameOfSaveCurrentSearchInSolvedTicket (String EnterNSaveCurrentSearchInSolvedTicket) {
        WebElement  ENTERNAMEOFSAVECURRENTSEARCHINSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterNameOfSaveCurrentSearchInSolvedTicket));
        ENTERNAMEOFSAVECURRENTSEARCHINSOLVEDTICKET.sendKeys(EnterNSaveCurrentSearchInSolvedTicket);
    }
    public void  ClickOnTheAddSaveCurrentSearchInSolvedTicket () {
        WebElement  ADDSAVECURRENTSEARCHINSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAddSaveCurrenySearchInSolvedTicket));
        ADDSAVECURRENTSEARCHINSOLVEDTICKET.click();
    }
    public void ClickOnTheShowAsMapInSolvedTicket() {
        WebElement  CLICKSHOWASMAPINSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickShowAsMapInSolvedTicket));
        CLICKSHOWASMAPINSOLVEDTICKET.click();
    }
    public void ClickOnTheTrasBinInSolvedTicket() {
        WebElement  CLICKSHOWTRASBININSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickShowAsTrasBinInSolvedTicket));
        CLICKSHOWTRASBININSOLVEDTICKET.click();
    }
    public void ClickOnTheShowToggleSearchInSolvedTicket() {
        WebElement  CLICKSHOWTOGGLESEARCHINSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickShowToggleSearchInSolvedTicket));
        CLICKSHOWTOGGLESEARCHINSOLVEDTICKET.click();
    }
    public void ClickOnTheRowandPageInSolvedTicket() {
        WebElement  CLICKROWANDPAGEINSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickRowAndPageOfSolvedTicket));
        CLICKROWANDPAGEINSOLVEDTICKET.click();
    }
    public void SelectTheRowandPageInSolvedTicket() {
        WebElement  SELECTROWANDPAGEINSOLVEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectRowandPageOfSolvedTicket));
        SELECTROWANDPAGEINSOLVEDTICKET.click();
    }





}
