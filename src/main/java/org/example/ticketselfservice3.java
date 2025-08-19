package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ticketselfservice3 {


    private WebDriver driver;
    private WebDriverWait wait;

    // Define locators
    private By usernameField = By.xpath("(//input[@class='form-control'])[1]");
    private By passwordField = By.xpath("(//input[@class='form-control'])[2]");
    private By Login = By.xpath("//button[@class='btn btn-primary w-100']");
    private By ClickHome =By.xpath("//span[text()='Home']");
    //ClosedTicket
    private By ClickClosedTicket =By.xpath("(//span[normalize-space()='Closed'])[1]");
    private By SeeClosedTicket =By.xpath("(//a[normalize-space()='Test'])[1]");
    private By ClickBlankInClosedTicket =By.xpath("(//a[@aria-label='Blank'])[1]");
    private By ClickSeeTicketDetailsInClosedTicket =By.xpath("(//span[normalize-space()='Ticket'])[1]");
    private By SeeActorsInClosedTicket =By.xpath("(//button[@data-bs-target='#actors'])[1]");
    private By SeeServiceLevelsInClosedTicket =By.xpath("(//span[normalize-space()='Service levels'])[1]");
    private By SeeLinkedTicketClosedTicket =By.xpath("(//button[@data-bs-target='#linked_tickets'])[1]");
    private By ClickAnswerClosedTicket =By.xpath("(//button[contains(@class,'btn btn-primary answer-action mb-2')])[1]");
    private By ClickAnswerDescriptionofClosedTicket =By.xpath("(//div[@class='tox-sidebar-wrap'])[1]");
    private By SelectNumberDescriptionOfAnswerInClosedTicket =By.xpath("(//*[name()='svg'])[10]");
    private By ClickAddOfAnswerinClosedTicket =By.xpath("(//button[@name='add'])[1]");
    private By ClickOnTimeFilterOfClosedTicket =By.xpath("(//i[@class='ti ti-filter'])[1]");
    private By SelectTimeLineFilterOfClosedTicket =By.xpath("(//input[@id='timeline-filter-documents'])[1]");
    private By ClickOnStatisticsinClosedTicket =By.xpath("(//a[normalize-space()='Statistics'])[1]");
    private By ClickOnApprovalInClosedTicket =By.xpath("(//a[normalize-space()='Approvals'])[1]");
    private By ClickOnKnowledgeBaseInClosedTicket =By.xpath("(//a[normalize-space()='Knowledge base'])[1]");
    private By ClickOnItemInClosedTicket =By.xpath("(//a[normalize-space()='Items'])[1]");
    private By ClickOnAllInClosedTicket =By.xpath("(//a[normalize-space()='All'])[1]");
    private By ClickSearchNewTicketInClosedTicket =By.xpath("(//a[@title='Search'])[1]");
    private By ClickSelectTheSearchNewTicketInClosedTicket =By.xpath("(//span[@role='presentation'])[6]");
    private By SelectSearchNewTicketInClosedTicket =By.xpath("(//li[@role='option'])[1]");
    private By AgainClickSearchNewTicketInClosedTicket =By.xpath("(//button[@name='search'])[1]");
    private By ClickOnListInClosedTicket =By.xpath("(//a[@title='Lists'])[1]");
    private By ClosePanelInClosedTicket =By.xpath("(//button[@class='btn btn-sm btn-icon btn-ghost-secondary ms-1 close-saved-searches-panel'])[1]");
    private By AddRuleInClosedTicket =By.xpath("(//button[@class='btn btn-sm btn-outline-secondary me-1'])[1]");
    private By ClickRuleStatusInClosedTicket =By.xpath("(//span[@role='presentation'])[4]");
    private By SelectRuleStatusInClosedTicket =By.xpath("(//li[@role='option'])[6]");
    private By DeleteRuleInClosedTicket =By.xpath("(//button[@class='btn btn-sm btn-icon btn-ghost-secondary remove-search-criteria'])[1]");
    private By AddGlobalRuleInClosedTicket =By.xpath("(//button[@class='btn btn-sm btn-outline-secondary me-1'])[2]");
    private By ClickGlobalRuleStatusInClosedTicket =By.xpath("(//span[@role='presentation'])[4]");
    private By SelectGlobalRuleStatusInClosedTicket =By.xpath("(//li[@role='option'])[6]");
    private By DeleteGlobalRuleInClosedTicket =By.xpath("(//i[@title='Delete a global rule'])[1]");
    private By AddGroupInClosedTicket =By.xpath("(//button[@class='btn btn-sm btn-outline-secondary me-1'])[3]");
    private By ClickGroupStatusInClosedTicket =By.xpath("(//span[@class='select2-selection__rendered'])[9]");
    private By SelectGroupInClosedTicket =By.xpath("(//li[@role='option'])[6]");
    private By DeleteGroupInClosedTicket =By.xpath("(//button[@class='btn btn-sm btn-icon btn-ghost-secondary remove-search-criteria'])[1]");
    private By ClickSaveCurrentSearchInClosedTicket =By.xpath("(//a[@title='Save current search'])[1]");
    private By EnterNameOfSaveCurrentSearchInClosedTicket =By.xpath("(//input[@name='name'])[1]");
    private By ClickAddSaveCurrenySearchInClosedTicket =By.xpath("(//button[@name='add'])[1]");
    private By ClickShowAsMapInClosedTicket =By.xpath("(//input[@class='form-check-input ms-0 me-1 mt-0'])[1]");
    private By ClickShowAsTrasBinInClosedTicket =By.xpath("(//input[@class='form-check-input ms-0 me-1 mt-0'])[2]");
    private By ClickShowToggleSearchInClosedTicket =By.xpath("(//input[@class='form-check-input ms-0 me-1 mt-0 fold-search'])[1]");
    private By ClickRowAndPageOfClosedTicket =By.xpath("(//select[@class='form-select form-select-sm mx-1 d-inline-block w-auto search-limit-dropdown'])[1]");
    private By SelectRowandPageOfClosedTicket =By.xpath("(//option[@value='5'])[2]");
    //DeletedTicket
    private By ClickDeletedTicket =By.xpath("(//span[normalize-space()='Deleted'])[1]");
    private By SeeDeletedTicket =By.xpath("(//a[normalize-space()='testing'])[1]");
    private By ClickBlankInDeletedTicket =By.xpath("(//a[@aria-label='Blank'])[1]");
    private By ClickSeeTicketDetailsInDeletedTicket =By.xpath("(//span[normalize-space()='Ticket'])[1]");
    private By SeeActorsInDeletedTicket =By.xpath("(//button[@data-bs-target='#actors'])[1]");
    private By SeeServiceLevelsInDeletedTicket =By.xpath("(//span[normalize-space()='Service levels'])[1]");
    private By SeeLinkedTicketDeletedTicket =By.xpath("(//button[@data-bs-target='#linked_tickets'])[1]");
    private By ClickAnswerDeletedTicket =By.xpath("(//button[contains(@class,'btn btn-primary answer-action mb-2')])[1]");
    private By ClickAnswerDescriptionofDeletedTicket =By.xpath("(//div[@class='tox-sidebar-wrap'])[1]");
    private By SelectNumberDescriptionOfAnswerInDeletedTicket =By.xpath("(//*[name()='svg'])[10]");
    private By ClickAddOfAnswerinDeletedicket =By.xpath("(//button[@name='add'])[1]");
    private By ClickOnTimeFilterOfDeletedTicket =By.xpath("(//i[@class='ti ti-filter'])[1]");
    private By SelectTimeLineFilterOfDeletedTicket =By.xpath("(//input[@id='timeline-filter-documents'])[1]");
    private By ClickOnStatisticsinDeletedTicket =By.xpath("(//a[normalize-space()='Statistics'])[1]");
    private By ClickOnApprovalInDeletedTicket =By.xpath("(//a[normalize-space()='Approvals'])[1]");
    private By ClickOnKnowledgeBaseInDeletedTicket =By.xpath("(//a[normalize-space()='Knowledge base'])[1]");
    private By ClickOnItemInDeletedTicket =By.xpath("(//a[normalize-space()='Items'])[1]");
    private By ClickOnAllInDeletedTicket =By.xpath("(//a[normalize-space()='All'])[1]");
    private By ClickSearchNewTicketInDeletedTicket =By.xpath("(//a[@title='Search'])[1]");
    private By ClickSelectTheSearchNewTicketInDeletedTicket =By.xpath("(//span[@role='presentation'])[6]");
    private By SelectSearchNewTicketInDeletedTicket =By.xpath("(//li[@role='option'])[1]");
    private By AgainClickSearchNewTicketInDeletedTicket =By.xpath("(//button[@name='search'])[1]");
    private By ClickOnListInDeletedTicket =By.xpath("(//a[@title='Lists'])[1]");
    private By ClosePanelInDeletedTicket =By.xpath("(//button[@class='btn btn-sm btn-icon btn-ghost-secondary ms-1 close-saved-searches-panel'])[1]");
    private By AddRuleInDeletedTicket =By.xpath("(//button[@class='btn btn-sm btn-outline-secondary me-1'])[1]");
    private By ClickRuleStatusInDeletedTicket =By.xpath("(//span[@role='presentation'])[4]");
    private By SelectRuleStatusInDeletedTicket =By.xpath("(//li[@role='option'])[6]");
    private By DeleteRuleInDeletedTicket =By.xpath("(//button[@class='btn btn-sm btn-icon btn-ghost-secondary remove-search-criteria'])[1]");
    private By AddGlobalRuleInDeletedTicket =By.xpath("(//button[@class='btn btn-sm btn-outline-secondary me-1'])[2]");
    private By ClickGlobalRuleStatusInDeletedTicket =By.xpath("(//span[@role='presentation'])[4]");
    private By SelectGlobalRuleStatusInDeletedTicket =By.xpath("(//li[@role='option'])[6]");
    private By DeleteGlobalRuleInDeletedTicket =By.xpath("(//i[@title='Delete a global rule'])[1]");
    private By AddGroupInDeletedTicket =By.xpath("(//button[@class='btn btn-sm btn-outline-secondary me-1'])[3]");
    private By ClickGroupStatusInDeletedTicket =By.xpath("(//span[@class='select2-selection__rendered'])[9]");
    private By SelectGroupInDeletedTicket =By.xpath("(//li[@role='option'])[6]");
    private By DeleteGroupInDeletedTicket =By.xpath("(//button[@class='btn btn-sm btn-icon btn-ghost-secondary remove-search-criteria'])[1]");
    private By ClickSaveCurrentSearchInDeletedTicket =By.xpath("(//a[@title='Save current search'])[1]");
    private By EnterNameOfSaveCurrentSearchInDeletedTicket =By.xpath("(//input[@name='name'])[1]");
    private By ClickAddSaveCurrenySearchInDeletedTicket =By.xpath("(//button[@name='add'])[1]");
    private By ClickShowAsMapInDeletedTicket =By.xpath("(//input[@class='form-check-input ms-0 me-1 mt-0'])[1]");
    private By ClickShowAsTrasBinInDeletedTicket =By.xpath("(//input[@class='form-check-input ms-0 me-1 mt-0'])[2]");
    private By ClickShowToggleSearchInDeletedTicket =By.xpath("(//input[@class='form-check-input ms-0 me-1 mt-0 fold-search'])[1]");
    private By ClickRowAndPageOfDeletedTicket =By.xpath("(//select[@class='form-select form-select-sm mx-1 d-inline-block w-auto search-limit-dropdown'])[1]");
    private By SelectRowandPageOfDeletedTicket =By.xpath("(//option[@value='5'])[2]");
    //Ticket
private By ClickOnTicket =By.xpath("(//a[@href='/front/ticket.php'])[1]");
private By SeeTicket =By.xpath("(//a[normalize-space()='BA TEst'])[1]");
private By ClickSeeTicketDetailsInTicket =By.xpath("(//span[normalize-space()='Ticket'])[1]");
    private By SeeActorsInTicket =By.xpath("(//span[normalize-space()='Actors'])[1]");
    private By SeeServiceLevelsInTicket =By.xpath("(//span[normalize-space()='Service levels'])[1]");
    private By SeeLinkedTicketTicket =By.xpath("(//button[@data-bs-target='#linked_tickets'])[1]");
    private By ClickAnswerTicket =By.xpath("(//button[contains(@class,'btn btn-primary answer-action mb-2')])[1]");
    private By ClickAnswerDescriptionofTicket =By.xpath("(//div[@class='tox-sidebar-wrap'])[1]");
    private By SelectNumberDescriptionOfAnswerInTicket =By.xpath("(//*[name()='svg'])[10]");
    private By ClickAddOfAnswerinTicket =By.xpath("(//button[@name='add'])[1]");
    private By ClickOnTimeFilterOfTicket =By.xpath("(//i[@class='ti ti-filter'])[1]");
    private By SelectTimeLineFilterOfTicket =By.xpath("(//input[@id='timeline-filter-documents'])[1]");
    private By ClickOnStatisticsinTicket =By.xpath("(//a[normalize-space()='Statistics'])[1]");
    private By ClickOnApprovalInTicket =By.xpath("(//a[@title='Approvals 1'])[1]");
    private By ClickOnKnowledgeBaseInTicket =By.xpath("(//a[normalize-space()='Knowledge base'])[1]");
    private By ClickOnItemInTicket =By.xpath("(//a[normalize-space()='Items'])[1]");
    private By ClickOnAllInTicket =By.xpath("(//a[normalize-space()='All'])[1]");
    private By ClickBlankInTicket =By.xpath("(//a[@aria-label='Blank'])[1]");
    private By ClickSearchNewTicketInTicket =By.xpath("(//a[@title='Search'])[1]");
    private By ClickSelectTheSearchNewTicketInTicket =By.xpath("(//span[@role='presentation'])[6]");
    private By SelectSearchNewTicketInTicket =By.xpath("(//li[@role='option'])[1]");
    private By AgainClickSearchNewTicketInTicket =By.xpath("(//button[@name='search'])[1]");
    private By ClickOnListInTicket =By.xpath("(//a[@title='Lists'])[1]");
    private By ClosePanelInTicket =By.xpath("(//button[@class='btn btn-sm btn-icon btn-ghost-secondary ms-1 close-saved-searches-panel'])[1]");
    private By AddRuleInTicket =By.xpath("(//button[@class='btn btn-sm btn-outline-secondary me-1'])[1]");
    private By ClickRuleStatusInTicket =By.xpath("(//span[@role='presentation'])[4]");
    private By SelectRuleStatusInTicket =By.xpath("(//li[@role='option'])[6]");
    private By DeleteRuleInTicket =By.xpath("(//button[@class='btn btn-sm btn-icon btn-ghost-secondary remove-search-criteria'])[1]");
    private By AddGlobalRuleInTicket =By.xpath("(//button[@class='btn btn-sm btn-outline-secondary me-1'])[2]");
    private By ClickGlobalRuleStatusInTicket =By.xpath("(//span[@role='presentation'])[4]");
    private By SelectGlobalRuleStatusInTicket =By.xpath("(//li[@role='option'])[6]");
    private By DeleteGlobalRuleInTicket =By.xpath("(//i[@title='Delete a global rule'])[1]");
    private By AddGroupInTicket =By.xpath("(//button[@class='btn btn-sm btn-outline-secondary me-1'])[3]");
    private By ClickGroupStatusInTicket =By.xpath("(//span[@class='select2-selection__rendered'])[9]");
    private By SelectGroupInTicket =By.xpath("(//li[@role='option'])[6]");
    private By DeleteGroupInTicket =By.xpath("(//button[@class='btn btn-sm btn-icon btn-ghost-secondary remove-search-criteria'])[1]");
    private By ClickSaveCurrentSearchInTicket =By.xpath("(//a[@title='Save current search'])[1]");
    private By EnterNameOfSaveCurrentSearchInTicket =By.xpath("(//input[@name='name'])[1]");
    private By ClickAddSaveCurrenySearchInTicket =By.xpath("(//button[@name='add'])[1]");
    private By ClickShowAsMapInTicket =By.xpath("(//input[@class='form-check-input ms-0 me-1 mt-0'])[1]");
    private By ClickShowAsTrasBinInTicket =By.xpath("(//input[@class='form-check-input ms-0 me-1 mt-0'])[2]");
    private By ClickShowToggleSearchInTicket =By.xpath("(//input[@class='form-check-input ms-0 me-1 mt-0 fold-search'])[1]");
    private By ClickRowAndPageOfTicket =By.xpath("(//select[@class='form-select form-select-sm mx-1 d-inline-block w-auto search-limit-dropdown'])[1]");
    private By SelectRowandPageOfTicket =By.xpath("(//option[@value='5'])[2]");
//FAQ
    private By ClickFAQ=By.xpath("(//a[@href='/front/helpdesk.faq.php'])[1]");
private By ClickRecentEntities =By.xpath("(//a[@title='This item is part of the FAQ'][normalize-space()='How to update personal Information in Helpion'])[1]");
private By ClickLastUpdateEntities=By.xpath("(//a[@title='This item is part of the FAQ'][normalize-space()='How to update personal Information in Helpion'])[2]");
private By ClickMostPouplarQuestions =By.xpath("(//a[@title='This item is part of the FAQ'][normalize-space()='How to update personal Information in Helpion'])[3]");
private By SeeBrowse =By.xpath("(//a[normalize-space()='Browse'])[1]");
private By SSerachEntites =By.xpath("(//input[@name='contains'])[1]");
private By ClickSearch =By.xpath("(//input[@value='Search'])[1]");
private By ClickYoutubetutorial =By.xpath("(//span[@class='b'])[1]");
private By RootCategory =By.xpath("//input[@class='browser_tree_search']");
private By ClickChangeNumberOfDisplayInFAQ =By.xpath("(//span[@role='presentation'])[4]");
private By SelectChangeNumberofDisplayInFAQ =By.xpath("(//li[@role='option'])[1]");


    // Constructor to initialize driver
    public ticketselfservice3(WebDriver driver) {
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
    public void clickonTheClosedTicket() {
        WebElement CLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickClosedTicket));
        CLOSEDTICKET.click();
    }
    public void ClickOnTheBlankInClosedTicket() {
        WebElement  CLICKONBLANKCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickBlankInClosedTicket));
        CLICKONBLANKCLOSEDTICKET.click();
    }
    public void SeeTheClosedTicket() {
        WebElement SEECLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SeeClosedTicket));
        SEECLOSEDTICKET.click();
    }
    public void SeeTheTicketDetailInClosedTicket() {
        WebElement  SEETICKETDETAILSINCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSeeTicketDetailsInClosedTicket));
        SEETICKETDETAILSINCLOSEDTICKET.click();
    }
    public void SeeTheActorsInClosedTicket() {
        WebElement  SEEACTORSINCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SeeActorsInClosedTicket));
        SEEACTORSINCLOSEDTICKET.click();
    }
    public void SeeTheServiceLevelsInClosedTicket() {
        WebElement  SEESERVICELEVELINCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SeeServiceLevelsInClosedTicket));
        SEESERVICELEVELINCLOSEDTICKET.click();
    }
    public void SeeTheLinkedTicketInClosedTicket() {
        WebElement  SEELINKEDTICKETINCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SeeLinkedTicketClosedTicket));
        SEELINKEDTICKETINCLOSEDTICKET.click();
    }
    public void ClickAnswerInClosedTicket() {
        WebElement  CLICKANSWERINCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAnswerClosedTicket));
        CLICKANSWERINCLOSEDTICKET.click();
    }
    public void ClickAnswerDescriptionofClosedTicket()
    {
        WebElement  ANSWERDESCRIPTIONINCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAnswerDescriptionofClosedTicket));
        ANSWERDESCRIPTIONINCLOSEDTICKET.click();
    }
    public void SelectNumberDescriptionOfAnswerInClosedTicket()
    {
        WebElement  NUMBERDESCRIPTIONOFANSWERINCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectNumberDescriptionOfAnswerInClosedTicket));
        NUMBERDESCRIPTIONOFANSWERINCLOSEDTICKET.click();
    }
    public void ClickAddOfAnswerinClosedTicket()
    {
        WebElement  ADDOFANSWERINCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAddOfAnswerinClosedTicket));
        ADDOFANSWERINCLOSEDTICKET.click();
    }
    public void ClickOnTimeLineFilterinClosedTicket()
    {
        WebElement  CLICKTIMELINEFILTERINCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnTimeFilterOfClosedTicket));
        CLICKTIMELINEFILTERINCLOSEDTICKET.click();
    }
    public void SelectTheTimeLineFilterinClosedTicket()
    {
        WebElement  SELECTTIMEFILTERINCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectTimeLineFilterOfClosedTicket));
        SELECTTIMEFILTERINCLOSEDTICKET.click();
    }
    public void ClickOnTheStatisticsInClosedTicket()
    {
        WebElement  CLICKSTATISTICSINCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnStatisticsinClosedTicket));
        CLICKSTATISTICSINCLOSEDTICKET.click();
    }
    public void ClickOnTheApprovalInClosedTicket()
    {
        WebElement  CLICKAPPROVALINCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnApprovalInClosedTicket));
        CLICKAPPROVALINCLOSEDTICKET.click();
    }
    public void ClickOnTheKnowledgeBaseInClosedTicket()
    {
        WebElement  CLICKKNOWLEDGEBASEINCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnKnowledgeBaseInClosedTicket));
        CLICKKNOWLEDGEBASEINCLOSEDTICKET.click();
    }
    public void ClickOnTheItemInClosedTicket()
    {
        WebElement  CLICKITEMINCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnItemInClosedTicket));
        CLICKITEMINCLOSEDTICKET.click();
    }
    public void ClickOnTheAllInClosedTicket()
    {
        WebElement  CLICKALLINCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnAllInClosedTicket));
        CLICKALLINCLOSEDTICKET.click();
    }
    public void ClickOnTheSearchNewTicketinClosedTicket() {
        WebElement  CLICKSEARCHNEWTICKETINCLOSEDTICKET = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSearchNewTicketInClosedTicket));
        CLICKSEARCHNEWTICKETINCLOSEDTICKET.click();
    }

    public void  ClickOnTheSelectTheSearchNewTicketInClosedTicket() {
        WebElement  CLICKSELECTSEARCHNEWINCLOSEDTICKT= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSelectTheSearchNewTicketInClosedTicket));
        CLICKSELECTSEARCHNEWINCLOSEDTICKT.click();
    }
    public void  SelectTheeSearchNewTicketInClosedTicket() {
        WebElement  SELECTTHEESEARCHNEWTICKETINCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectSearchNewTicketInClosedTicket));
        SELECTTHEESEARCHNEWTICKETINCLOSEDTICKET.click();
    }
    public void AgainClickOnTheSearchNewTicketInClosedTicket () {
        WebElement  AGAINCLICKONTHESEARCHNEWTICKETINCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(AgainClickSearchNewTicketInClosedTicket));
        AGAINCLICKONTHESEARCHNEWTICKETINCLOSEDTICKET.click();
    }
    public void  ClickOnTheListInClosedTicket() {
        WebElement  CLICKLISTINCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnListInClosedTicket));
        CLICKLISTINCLOSEDTICKET.click();
    }
    public void  ClickOnClosePanelInClosedTicket() {
        WebElement  CLOSEPANELINCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClosePanelInClosedTicket));
        CLOSEPANELINCLOSEDTICKET.click();
    }
    public void  ClickOnAddRuleInClosedTicket() {
        WebElement  ADDRULEINCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(AddRuleInClosedTicket));
        ADDRULEINCLOSEDTICKET.click();
    }
    public void  ClickOnTheRuleStatusInClosedTicket() {
        WebElement  CLICKRULESTATUSINCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickRuleStatusInClosedTicket));
        CLICKRULESTATUSINCLOSEDTICKET.click();
    }
    public void SelectRuleStatusInClosedTicket () {
        WebElement  SELECTRULESTATUSINCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectRuleStatusInClosedTicket));
        SELECTRULESTATUSINCLOSEDTICKET.click();
    }
    public void DeleteTheRuleInClosedTicket () {
        WebElement  DELETERULEINCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(DeleteRuleInClosedTicket));
        DELETERULEINCLOSEDTICKET.click();
    }
    public void AddTheGlobalTheRuleInClosedTicket () {
        WebElement  ADDGLOBALRULEINCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(AddGlobalRuleInClosedTicket));
        ADDGLOBALRULEINCLOSEDTICKET.click();
    }
    public void ClickTheGlobalTheRuleStatusInClosedTicket () {
        WebElement  CLICKGLOBALRULESTATUSINCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickGlobalRuleStatusInClosedTicket));
        CLICKGLOBALRULESTATUSINCLOSEDTICKET.click();
    }
    public void SelectTheGlobalTheRuleStatusInClosedTicket () {
        WebElement  SELECTGLOBALRULESTATUSINCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectGlobalRuleStatusInClosedTicket));
        SELECTGLOBALRULESTATUSINCLOSEDTICKET.click();
    }
    public void DeleteTheGlobalTheRuleInClosedTicket () {
        WebElement  DELETEGLOBALRULESTATUSINCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(DeleteGlobalRuleInClosedTicket));
        DELETEGLOBALRULESTATUSINCLOSEDTICKET.click();
    }
    public void AddTheGroupInClosedTicket() {
        WebElement  ADDGROUPINCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(AddGroupInClosedTicket));
        ADDGROUPINCLOSEDTICKET.click();
    }
    public void ClickOnTheGroupStatusInClosedTicket () {
        WebElement  CLICKONTHEGROUPSTATUSINCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickGroupStatusInClosedTicket));
        CLICKONTHEGROUPSTATUSINCLOSEDTICKET.click();
    }
    public void SelectTheGroupStatusInClosedTicket () {
        WebElement  SELECTTHEGROUPSTATUSINCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectGroupInClosedTicket));
        SELECTTHEGROUPSTATUSINCLOSEDTICKET.click();
    }
    public void DeleteTheGroupInClosedTicket () {
        WebElement  DELETETHEGROUPINCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(DeleteGroupInClosedTicket));
        DELETETHEGROUPINCLOSEDTICKET.click();
    }
    public void  ClickOnTheSaveCurrentSearchInClosedTicket () {
        WebElement  CLICKAVECURRENTSEARCHINCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSaveCurrentSearchInClosedTicket));
        CLICKAVECURRENTSEARCHINCLOSEDTICKET.click();
    }
    public void  EnterTheNameOfSaveCurrentSearchInClosedTicket (String EnterNSaveCurrentSearchInClosedTicket) {
        WebElement  ENTERNAMEOFSAVECURRENTSEARCHINCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterNameOfSaveCurrentSearchInClosedTicket));
        ENTERNAMEOFSAVECURRENTSEARCHINCLOSEDTICKET.sendKeys(EnterNSaveCurrentSearchInClosedTicket);
    }
    public void  ClickOnTheAddSaveCurrentSearchInClosedTicket () {
        WebElement  ADDSAVECURRENTSEARCHINCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAddSaveCurrenySearchInClosedTicket));
        ADDSAVECURRENTSEARCHINCLOSEDTICKET.click();
    }
    public void ClickOnTheShowAsMapInClosedTicket() {
        WebElement  CLICKSHOWASMAPINCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickShowAsMapInClosedTicket));
        CLICKSHOWASMAPINCLOSEDTICKET.click();
    }
    public void ClickOnTheTrasBinInClosedTicket() {
        WebElement  CLICKSHOWTRASBININCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickShowAsTrasBinInClosedTicket));
        CLICKSHOWTRASBININCLOSEDTICKET.click();
    }
    public void ClickOnTheShowToggleSearchInClosedTicket() {
        WebElement  CLICKSHOWTOGGLESEARCHINCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickShowToggleSearchInClosedTicket));
        CLICKSHOWTOGGLESEARCHINCLOSEDTICKET.click();
    }
    public void ClickOnTheRowandPageInClosedTicket() {
        WebElement  CLICKROWANDPAGEINCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickRowAndPageOfClosedTicket));
        CLICKROWANDPAGEINCLOSEDTICKET.click();
    }
    public void SelectTheRowandPageInClosedTicket() {
        WebElement  SELECTROWANDPAGEINCLOSEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectRowandPageOfClosedTicket));
        SELECTROWANDPAGEINCLOSEDTICKET.click();
    }
    public void clickonTheDeletedTicket() {
        WebElement DELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDeletedTicket));
        DELETEDTICKET.click();
    }
    public void SeeTheDeletedTicket() {
        WebElement SEEDELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SeeDeletedTicket));
        SEEDELETEDTICKET.click();
    }
    public void SeeTheTicketDetailInDeletedTicket() {
        WebElement  SEETICKETDETAILSINDELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSeeTicketDetailsInDeletedTicket));
        SEETICKETDETAILSINDELETEDTICKET.click();
    }
    public void SeeTheActorsInDeletedTicket() {
        WebElement  SEEACTORSINDELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SeeActorsInDeletedTicket));
        SEEACTORSINDELETEDTICKET.click();
    }
    public void SeeTheServiceLevelsInDeletedTicket() {
        WebElement  SEESERVICELEVELINDELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SeeServiceLevelsInDeletedTicket));
        SEESERVICELEVELINDELETEDTICKET.click();
    }
    public void SeeTheLinkedTicketInDeletedTicket() {
        WebElement  SEELINKEDTICKETINDELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SeeLinkedTicketDeletedTicket));
        SEELINKEDTICKETINDELETEDTICKET.click();
    }
    public void ClickAnswerInDeletedTicket() {
        WebElement  CLICKANSWERINSDELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAnswerDeletedTicket));
        CLICKANSWERINSDELETEDTICKET.click();
    }
    public void ClickAnswerDescriptionofDeletedTicket()
    {
        WebElement  ANSWERDESCRIPTIONINDELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAnswerDescriptionofDeletedTicket));
        ANSWERDESCRIPTIONINDELETEDTICKET.click();
    }
    public void SelectNumberDescriptionOfAnswerInDeletedTicket()
    {
        WebElement  NUMBERDESCRIPTIONOFANSWERINDELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectNumberDescriptionOfAnswerInDeletedTicket));
        NUMBERDESCRIPTIONOFANSWERINDELETEDTICKET.click();
    }
    public void ClickAddOfAnswerinDeletedTicket()
    {
        WebElement  ADDOFANSWERINDELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAddOfAnswerinDeletedicket));
        ADDOFANSWERINDELETEDTICKET.click();
    }
    public void ClickOnTimeLineFilterinDeletedTicket()
    {
        WebElement  CLICKTIMELINEFILTERINDELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnTimeFilterOfDeletedTicket));
        CLICKTIMELINEFILTERINDELETEDTICKET.click();
    }
    public void SelectTheTimeLineFilterinDeletedTicket()
    {
        WebElement  SELECTTIMEFILTERINDELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectTimeLineFilterOfDeletedTicket));
        SELECTTIMEFILTERINDELETEDTICKET.click();
    }
    public void ClickOnTheStatisticsInDeletedTicket()
    {
        WebElement  CLICKSTATISTICSINDELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnStatisticsinDeletedTicket));
        CLICKSTATISTICSINDELETEDTICKET.click();
    }
    public void ClickOnTheApprovalInDeletedTicket()
    {
        WebElement  CLICKAPPROVALINDELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnApprovalInDeletedTicket));
        CLICKAPPROVALINDELETEDTICKET.click();
    }
    public void ClickOnTheKnowledgeBaseInDeletedTicket()
    {
        WebElement  CLICKKNOWLEDGEBASEINDELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnKnowledgeBaseInDeletedTicket));
        CLICKKNOWLEDGEBASEINDELETEDTICKET.click();
    }
    public void ClickOnTheItemInDeletedTicket()
    {
        WebElement  CLICKITEMINDELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnItemInDeletedTicket));
        CLICKITEMINDELETEDTICKET.click();
    }
    public void ClickOnTheAllInDeletedTicket()
    {
        WebElement  CLICKALLINDELETED= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnAllInDeletedTicket));
        CLICKALLINDELETED.click();
    }
    public void ClickOnTheBlankInDeletedTicket() {
        WebElement  CLICKONBLANKDELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickBlankInTicket));
        CLICKONBLANKDELETEDTICKET.click();
    }
    public void ClickOnTheSearchNewTicketinDeletedTicket() {
        WebElement  CLICKSEARCHNEWTICKETINDELETEDTICKET = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSearchNewTicketInDeletedTicket));
        CLICKSEARCHNEWTICKETINDELETEDTICKET.click();
    }

    public void  ClickOnTheSelectTheSearchNewTicketInDeletedTicket() {
        WebElement  CLICKSELECTSEARCHNEWINDELETEDTICKT= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSelectTheSearchNewTicketInDeletedTicket));
        CLICKSELECTSEARCHNEWINDELETEDTICKT.click();
    }
    public void  SelectTheeSearchNewTicketInDeletedTicket() {
        WebElement  SELECTTHEESEARCHNEWTICKETINDELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectSearchNewTicketInDeletedTicket));
        SELECTTHEESEARCHNEWTICKETINDELETEDTICKET.click();
    }
    public void AgainClickOnTheSearchNewTicketInDeletedTicket () {
        WebElement  AGAINCLICKONTHESEARCHNEWTICKETINDELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(AgainClickSearchNewTicketInDeletedTicket));
        AGAINCLICKONTHESEARCHNEWTICKETINDELETEDTICKET.click();
    }
    public void  ClickOnTheListInDeletedTicket() {
        WebElement  CLICKLISTINDELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnListInDeletedTicket));
        CLICKLISTINDELETEDTICKET.click();
    }
    public void  ClickOnClosePanelInDeletedTicket() {
        WebElement  CLOSEPANELINDELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClosePanelInDeletedTicket));
        CLOSEPANELINDELETEDTICKET.click();
    }
    public void  ClickOnAddRuleInDeletedTicket() {
        WebElement  ADDRULEINDELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(AddRuleInDeletedTicket));
        ADDRULEINDELETEDTICKET.click();
    }
    public void  ClickOnTheRuleStatusInDeletedTicket() {
        WebElement  CLICKRULESTATUSINDELETEDICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickRuleStatusInDeletedTicket));
        CLICKRULESTATUSINDELETEDICKET.click();
    }
    public void SelectRuleStatusInDeletedTicket () {
        WebElement  SELECTRULESTATUSINDELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectRuleStatusInDeletedTicket));
        SELECTRULESTATUSINDELETEDTICKET.click();
    }
    public void DeleteTheRuleInDeletedTicket () {
        WebElement  DELETERULEINDELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(DeleteRuleInDeletedTicket));
        DELETERULEINDELETEDTICKET.click();
    }
    public void AddTheGlobalTheRuleInDeletedTicket () {
        WebElement  ADDGLOBALRULEINDELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(AddGlobalRuleInDeletedTicket));
        ADDGLOBALRULEINDELETEDTICKET.click();
    }
    public void ClickTheGlobalTheRuleStatusInDeletedTicket () {
        WebElement  CLICKGLOBALRULESTATUSINDELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickGlobalRuleStatusInDeletedTicket));
        CLICKGLOBALRULESTATUSINDELETEDTICKET.click();
    }
    public void SelectTheGlobalTheRuleStatusInDeletedTicket () {
        WebElement  SELECTGLOBALRULESTATUSINDELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectGlobalRuleStatusInDeletedTicket));
        SELECTGLOBALRULESTATUSINDELETEDTICKET.click();
    }
    public void DeleteTheGlobalTheRuleInDeletedTicket () {
        WebElement  DELETEGLOBALRULESTATUSINDELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(DeleteGlobalRuleInDeletedTicket));
        DELETEGLOBALRULESTATUSINDELETEDTICKET.click();
    }
    public void AddTheGroupInDeletedTicket() {
        WebElement  ADDGROUPINDELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(AddGroupInDeletedTicket));
        ADDGROUPINDELETEDTICKET.click();
    }
    public void ClickOnTheGroupStatusInDeletedTicket () {
        WebElement  CLICKONTHEGROUPSTATUSINDELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickGroupStatusInDeletedTicket));
        CLICKONTHEGROUPSTATUSINDELETEDTICKET.click();
    }
    public void SelectTheGroupStatusInDeletedTicket () {
        WebElement  SELECTTHEGROUPSTATUSINDELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectGroupInDeletedTicket));
        SELECTTHEGROUPSTATUSINDELETEDTICKET.click();
    }
    public void DeleteTheGroupInDeletedTicket () {
        WebElement  DELETETHEGROUPINDELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(DeleteGroupInDeletedTicket));
        DELETETHEGROUPINDELETEDTICKET.click();
    }
    public void  ClickOnTheSaveCurrentSearchInDeletedTicket () {
        WebElement  CLICKAVECURRENTSEARCHINDELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSaveCurrentSearchInDeletedTicket));
        CLICKAVECURRENTSEARCHINDELETEDTICKET.click();
    }
    public void  EnterTheNameOfSaveCurrentSearchInDeletedTicket (String EnterNSaveCurrentSearchInDeletedTicket) {
        WebElement  ENTERNAMEOFSAVECURRENTSEARCHINDELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterNameOfSaveCurrentSearchInDeletedTicket));
        ENTERNAMEOFSAVECURRENTSEARCHINDELETEDTICKET.sendKeys(EnterNSaveCurrentSearchInDeletedTicket);
    }
    public void  ClickOnTheAddSaveCurrentSearchInDeletedTicket () {
        WebElement  ADDSAVECURRENTSEARCHINDELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAddSaveCurrenySearchInDeletedTicket));
        ADDSAVECURRENTSEARCHINDELETEDTICKET.click();
    }
    public void ClickOnTheShowAsMapInDeletedTicket() {
        WebElement  CLICKSHOWASMAPINDELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickShowAsMapInDeletedTicket));
        CLICKSHOWASMAPINDELETEDTICKET.click();
    }
    public void ClickOnTheTrasBinInDeletedTicket() {
        WebElement  CLICKSHOWTRASBININDELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickShowAsTrasBinInDeletedTicket));
        CLICKSHOWTRASBININDELETEDTICKET.click();
    }
    public void ClickOnTheShowToggleSearchInDeletedTicket() {
        WebElement  CLICKSHOWTOGGLESEARCHINDELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickShowToggleSearchInDeletedTicket));
        CLICKSHOWTOGGLESEARCHINDELETEDTICKET.click();
    }
    public void ClickOnTheRowandPageInDeletedTicket() {
        WebElement  CLICKROWANDPAGEINDELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickRowAndPageOfDeletedTicket));
        CLICKROWANDPAGEINDELETEDTICKET.click();
    }
    public void SelectTheRowandPageInDeletedTicket() {
        WebElement  SELECTROWANDPAGEINDELETEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectRowandPageOfDeletedTicket));
        SELECTROWANDPAGEINDELETEDTICKET.click();
    }
    public void ClickOnTheTicket() {
        WebElement  CLICKTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnTicket));
        CLICKTICKET.click();
    }
    public void SeeTheTicket() {
        WebElement SEETICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SeeTicket));
        SEETICKET.click();
    }
    public void SeeTTheTicketDetailsInTicket() {
        WebElement  SEETICKETDETAILSINTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSeeTicketDetailsInTicket));
        SEETICKETDETAILSINTICKET.click();
    }
    public void SeeTheActorsInTicket() {
        WebElement  SEEACTORSINTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SeeActorsInTicket));
        SEEACTORSINTICKET.click();
    }
    public void SeeTheServiceLevelsInTicket() {
        WebElement  SEESERVICELEVELINTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SeeServiceLevelsInTicket));
        SEESERVICELEVELINTICKET.click();
    }
    public void SeeTheLinkedTicketInTicket() {
        WebElement  SEELINKEDTICKETINTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SeeLinkedTicketTicket));
        SEELINKEDTICKETINTICKET.click();
    }
    public void ClickAnswerInTicket() {
        WebElement  CLICKANSWERINTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAnswerTicket));
        CLICKANSWERINTICKET.click();
    }
    public void ClickAnswerDescriptionofTicket()
    {
        WebElement  ANSWERDESCRIPTIONINTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAnswerDescriptionofTicket));
        ANSWERDESCRIPTIONINTICKET.click();
    }
    public void SelectNumberDescriptionOfAnswerInTicket()
    {
        WebElement  NUMBERDESCRIPTIONOFANSWERINTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectNumberDescriptionOfAnswerInTicket));
        NUMBERDESCRIPTIONOFANSWERINTICKET.click();
    }
    public void ClickAddOfAnswerinTicket()
    {
        WebElement  ADDOFANSWERINTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAddOfAnswerinTicket));
        ADDOFANSWERINTICKET.click();
    }

    public void ClickOnTimeLineFilterinTicket()
    {
        WebElement  CLICKTIMELINEFILTERINTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnTimeFilterOfTicket));
        CLICKTIMELINEFILTERINTICKET.click();
    }
    public void SelectTheTimeLineFilterinTicket()
    {
        WebElement  SELECTTIMEFILTERINTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectTimeLineFilterOfTicket));
        SELECTTIMEFILTERINTICKET.click();
    }
    public void ClickOnTheStatisticsInTicket()
    {
        WebElement  CLICKSTATISTICSINTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnStatisticsinTicket));
        CLICKSTATISTICSINTICKET.click();
    }
    public void ClickOnTheApprovalInTicket()
    {
        WebElement  CLICKAPPROVALINTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnApprovalInTicket));
        CLICKAPPROVALINTICKET.click();
    }
    public void ClickOnTheKnowledgeBaseInTicket()
    {
        WebElement  CLICKKNOWLEDGEBASEINTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnKnowledgeBaseInTicket));
        CLICKKNOWLEDGEBASEINTICKET.click();
    }
    public void ClickOnTheItemInTicket()
    {
        WebElement  CLICKITEMINTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnItemInTicket));
        CLICKITEMINTICKET.click();
    }
    public void ClickOnTheAllInTicket()
    {
        WebElement  CLICKALLINTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnAllInTicket));
        CLICKALLINTICKET.click();
    }
    public void ClickOnTheBlankInTicket() {
        WebElement  CLICKONBLANKTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickBlankInTicket));
        CLICKONBLANKTICKET.click();
    }
    public void ClickOnTheSearchNewTicketinTicket() {
        WebElement  CLICKSEARCHNEWTICKETINTICKET = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSearchNewTicketInTicket));
        CLICKSEARCHNEWTICKETINTICKET.click();
    }

    public void  ClickOnTheSelectTheSearchNewTicketInTicket() {
        WebElement  CLICKSELECTSEARCHNEWTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSelectTheSearchNewTicketInTicket));
        CLICKSELECTSEARCHNEWTICKET.click();
    }
    public void  SelectTheeSearchNewTicketInTicket() {
        WebElement  SELECTTHEESEARCHNEWTICKETINTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectSearchNewTicketInTicket));
        SELECTTHEESEARCHNEWTICKETINTICKET.click();
    }
    public void AgainClickOnTheSearchNewTicketInTicket () {
        WebElement  AGAINCLICKONTHESEARCHNEWTICKETINTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(AgainClickSearchNewTicketInTicket));
        AGAINCLICKONTHESEARCHNEWTICKETINTICKET.click();
    }
    public void  ClickOnTheListInTicket() {
        WebElement  CLICKLISTINTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnListInTicket));
        CLICKLISTINTICKET.click();
    }
    public void  ClickOnClosePanelInTicket() {
        WebElement  CLOSEPANELINTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClosePanelInTicket));
        CLOSEPANELINTICKET.click();
    }
    public void  ClickOnAddRuleInTicket() {
        WebElement  ADDRULEINTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(AddRuleInTicket));
        ADDRULEINTICKET.click();
    }
    public void  ClickOnTheRuleStatusInTicket() {
        WebElement  CLICKRULESTATUSINTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickRuleStatusInTicket));
        CLICKRULESTATUSINTICKET.click();
    }
    public void SelectRuleStatusInTicket () {
        WebElement  SELECTRULESTATUSINTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectRuleStatusInTicket));
        SELECTRULESTATUSINTICKET.click();
    }
    public void DeleteTheRuleInTicket () {
        WebElement  DELETERULEINTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(DeleteRuleInTicket));
        DELETERULEINTICKET.click();
    }
    public void AddTheGlobalTheRuleInTicket () {
        WebElement  ADDGLOBALRULEINTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(AddGlobalRuleInTicket));
        ADDGLOBALRULEINTICKET.click();
    }
    public void ClickTheGlobalTheRuleStatusInTicket () {
        WebElement  CLICKGLOBALRULESTATUSINTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickGlobalRuleStatusInTicket));
        CLICKGLOBALRULESTATUSINTICKET.click();
    }
    public void SelectTheGlobalTheRuleStatusInTicket () {
        WebElement  SELECTGLOBALRULESTATUSINTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectGlobalRuleStatusInTicket));
        SELECTGLOBALRULESTATUSINTICKET.click();
    }
    public void DeleteTheGlobalTheRuleInTicket () {
        WebElement  DELETEGLOBALRULESTATUSINTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(DeleteGlobalRuleInTicket));
        DELETEGLOBALRULESTATUSINTICKET.click();
    }
    public void AddTheGroupInTicket() {
        WebElement  ADDGROUPINTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(AddGroupInTicket));
        ADDGROUPINTICKET.click();
    }
    public void ClickOnTheGroupStatusInTicket () {
        WebElement  CLICKONTHEGROUPSTATUSINTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickGroupStatusInTicket));
        CLICKONTHEGROUPSTATUSINTICKET.click();
    }
    public void SelectTheGroupStatusInTicket () {
        WebElement  SELECTTHEGROUPSTATUSINTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectGroupInTicket));
        SELECTTHEGROUPSTATUSINTICKET.click();
    }
    public void DeleteTheGroupInTicket () {
        WebElement  DELETETHEGROUPINTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(DeleteGroupInTicket));
        DELETETHEGROUPINTICKET.click();
    }
    public void  ClickOnTheSaveCurrentSearchInTicket () {
        WebElement  CLICKAVECURRENTSEARCHINTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSaveCurrentSearchInTicket));
        CLICKAVECURRENTSEARCHINTICKET.click();
    }
    public void  EnterTheNameOfSaveCurrentSearchInTicket (String EnterNSaveCurrentSearchInTicket) {
        WebElement  ENTERNAMEOFSAVECURRENTSEARCHINTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterNameOfSaveCurrentSearchInTicket));
        ENTERNAMEOFSAVECURRENTSEARCHINTICKET.sendKeys(EnterNSaveCurrentSearchInTicket);
    }
    public void  ClickOnTheAddSaveCurrentSearchInTicket () {
        WebElement  ADDSAVECURRENTSEARCHINTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAddSaveCurrenySearchInTicket));
        ADDSAVECURRENTSEARCHINTICKET.click();
    }
    public void ClickOnTheShowAsMapInTicket() {
        WebElement  CLICKSHOWASMAPINTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickShowAsMapInTicket));
        CLICKSHOWASMAPINTICKET.click();
    }
    public void ClickOnTheTrasBinInTicket() {
        WebElement  CLICKSHOWTRASBININTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickShowAsTrasBinInTicket));
        CLICKSHOWTRASBININTICKET.click();
    }
    public void ClickOnTheShowToggleSearchInTicket() {
        WebElement  CLICKSHOWTOGGLESEARCHINTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickShowToggleSearchInTicket));
        CLICKSHOWTOGGLESEARCHINTICKET.click();
    }
    public void ClickOnTheRowandPageInTicket() {
        WebElement  CLICKROWANDPAGEINTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickRowAndPageOfTicket));
        CLICKROWANDPAGEINTICKET.click();
    }
    public void SelectTheRowandPageInTicket() {
        WebElement  SELECTROWANDPAGEINTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectRowandPageOfTicket));
        SELECTROWANDPAGEINTICKET.click();
    }
    public void ClickOnTheFAQ() {
        WebElement  CLICKFAQ= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickFAQ));
        CLICKFAQ.click();
    }
    public void ClickOnRecentEntities() {
        WebElement  CLICKRECENTENTITES= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickRecentEntities));
        CLICKRECENTENTITES.click();
    }
    public void ClickOnLastUpdateEntities() {
        WebElement  CLICKLASTUPDATEENTITES= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickLastUpdateEntities));
        CLICKLASTUPDATEENTITES.click();
    }
    public void ClickOnTheMostPopularQuestions() {
        WebElement  CLICKMOSTPOPULARQUESTIONS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickMostPouplarQuestions));
        CLICKMOSTPOPULARQUESTIONS.click();
    }
    public void ClickOnTheBrowse() {
        WebElement  CLICKBROWSE= wait.until(ExpectedConditions.visibilityOfElementLocated(SeeBrowse));
        CLICKBROWSE.click();
    }
    public void EnterTheSearchEntites(String SearchTheEntites) {
        WebElement  ENTERSERACHENTITIES= wait.until(ExpectedConditions.visibilityOfElementLocated(SSerachEntites));
        ENTERSERACHENTITIES.sendKeys(SearchTheEntites);
    }
    public void ClickOnTheSearch() {
        WebElement  CLICKSEARCH= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSearch));
        CLICKSEARCH.click();
    }
    public void ClickOnTheGetyoutubetutorial() {
        WebElement  CLICKYOUTUBE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickYoutubetutorial));
        CLICKYOUTUBE.click();
    }
    public void EnterTheRootCategory(String RootTheCategory) {
        WebElement  ROOTCATEGORY= wait.until(ExpectedConditions.visibilityOfElementLocated(RootCategory));
        ROOTCATEGORY.sendKeys(RootTheCategory);
    }
    public void ClickOnTheChangeTheNumberOfItemInFAQ() {
        WebElement  CLICKCHANGENUMBER= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickChangeNumberOfDisplayInFAQ));
        CLICKCHANGENUMBER.click();
    }
    public void SelectOnTheChangeTheNumberOfItemInFAQ() {
        WebElement  SELECTCHANGENUMBER= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectChangeNumberofDisplayInFAQ));
        SELECTCHANGENUMBER.click();
    }






}
