package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ticketselfservice {



    private WebDriver driver;
    private WebDriverWait wait;

    // Define locators
    private By usernameField = By.xpath("(//input[@class='form-control'])[1]");
    private By passwordField = By.xpath("(//input[@class='form-control'])[2]");
    private By Login = By.xpath("//button[@class='btn btn-primary w-100']");
    private By ClickHome =By.xpath("//span[text()='Home']");
    //ProcessingTicket
private By ClickProcessingTicket =By.xpath("(//span[normalize-space()='Processing (assigned)'])[1]");
private By SeeProcessingTicket =By.xpath("(//a[normalize-space()='BA TEst'])[1]");
private By SeeProcessingTicketDetails =By.xpath("(//button[@data-bs-target='#item-main'])[1]");
private By ClickAnswerProcessingTicket =By.xpath("(//button[contains(@class,'btn btn-primary answer-action mb-2')])[1]");
private By ClickAnswerDescriptionofProcessingTicket =By.xpath("(//div[@class='tox-sidebar-wrap'])[1]");
private By SelectNumberDescriptionOfAnswerInProcessingTicket =By.xpath("(//*[name()='svg'])[10]");
private By ClickAddOfAnswerinProcessingTicket =By.xpath("(//button[@name='add'])[1]");
private By ClickOnTimeFilterOfProcessingTicket =By.xpath("(//i[@class='ti ti-filter'])[1]");
private By SelectTimeLineFilterOfProcessingTicket =By.xpath("(//input[@id='timeline-filter-documents'])[1]");
private By SeeActorOfProcessingTicket =By.xpath("(//button[@data-bs-target='#actors'])[1]");
private By SeeTheServiceLevelsOfProcessingTicket =By.xpath("(//button[@data-bs-target='#service-levels'])[1]");
private By SeeTheLinkedTicketOfProcessingTicket =By.xpath("(//button[@data-bs-target='#linked_tickets'])[1]");
private By ClickOnStatisticsinProcessingTicket =By.xpath("(//a[normalize-space()='Statistics'])[1]");
private By ClickOnApprovalInProcessingTicket =By.xpath("(//a[@title='Approvals 1'])[1]");
private By ClickOnKnowledgeBaseInProcessingTicket =By.xpath("(//a[normalize-space()='Knowledge base'])[1]");
private By ClickOnItemInProcessingTicket =By.xpath("(//a[normalize-space()='Items'])[1]");
private By ClickOnAllInProcessingTicket =By.xpath("(//a[normalize-space()='All'])[1]");
private By ClickSearchNewTicketInProcessingTicket =By.xpath("(//a[@title='Search'])[1]");
private By ClickSelectTheSearchNewTicketInProcessingTicket =By.xpath("(//span[@role='presentation'])[6]");
private By SelectSearchNewTicketInProcessingTicket =By.xpath("(//li[@role='option'])[1]");
private By AgainClickSearchNewTicketInProcessingTicket =By.xpath("(//button[@name='search'])[1]");
private By ClickOnListInProcessingTicket =By.xpath("(//a[@title='Lists'])[1]");
private By ClosePanelInProcessingTicket =By.xpath("(//button[@class='btn btn-sm btn-icon btn-ghost-secondary ms-1 close-saved-searches-panel'])[1]");
private By AddRuleInProcessingTicket =By.xpath("(//button[@class='btn btn-sm btn-outline-secondary me-1'])[1]");
private By ClickRuleStatusInProcessingTicket =By.xpath("(//span[@role='presentation'])[4]");
private By SelectRuleStatusInProcessingTicket =By.xpath("(//li[@role='option'])[3]");
private By DeleteRuleInProcessingTicket =By.xpath("(//button[@class='btn btn-sm btn-icon btn-ghost-secondary remove-search-criteria'])[1]");
private By AddGlobalRuleInProcessingTicket =By.xpath("(//button[@class='btn btn-sm btn-outline-secondary me-1'])[2]");
private By ClickGlobalRuleStatusInProcessingTicket =By.xpath("(//span[@role='presentation'])[4]");
private By SelectGlobalRuleStatusInProcessingTicket =By.xpath("(//li[@role='option'])[3]");
private By DeleteGlobalRuleInProcessingTicket =By.xpath("(//i[@title='Delete a global rule'])[1]");
private By AddGroupInProcessingTicket =By.xpath("(//button[@class='btn btn-sm btn-outline-secondary me-1'])[3]");
private By ClickGroupStatusInProcessingTicket =By.xpath("(//span[@class='select2-selection__rendered'])[9]");
private By SelectGroupInProcessingTicket =By.xpath("(//li[@role='option'])[1]");
private By DeleteGroupInProcessingTicket =By.xpath("(//button[@class='btn btn-sm btn-icon btn-ghost-secondary remove-search-criteria'])[1]");
private By ClickSaveCurrentSearchInProcessingTicket =By.xpath("(//a[@title='Save current search'])[1]");
private By EnterNameOfSaveCurrentSearchInProcessingTicket =By.xpath("(//input[@name='name'])[1]");
private By ClickAddSaveCurrenySearchInProcessingTicket =By.xpath("(//button[@name='add'])[1]");
private By ClickBlankInProcessingTicket =By.xpath("(//a[@aria-label='Blank'])[1]");
private By ClickShowAsMapInProcessingTicket =By.xpath("(//input[@class='form-check-input ms-0 me-1 mt-0'])[1]");
private By ClickShowAsTrasBinInProcessingTicket =By.xpath("(//input[@class='form-check-input ms-0 me-1 mt-0'])[2]");
private By ClickShowToggleSearchInProcessingTicket =By.xpath("(//input[@class='form-check-input ms-0 me-1 mt-0 fold-search'])[1]");
private By ClickRowAndPageOfProcessingTicket =By.xpath("(//select[@class='form-select form-select-sm mx-1 d-inline-block w-auto search-limit-dropdown'])[1]");
private By SelectRowandPageOfProcessingTicket =By.xpath("(//option[@value='5'])[2]");
//Planned Ticket
 private By ClickPlannedTicket =By.xpath("(//span[normalize-space()='Processing (planned)'])[1]");
private By ClickBlankInPlannedTicket =By.xpath("(//a[@aria-label='Blank'])[1]");
private By SeePlannedTicket =By.xpath("(//a[normalize-space()='BA TEst'])[1]");
private By ClickSeeTicketDetailsInPlannedTicket =By.xpath("(//span[normalize-space()='Ticket'])[1]");
private By SeeActorsInPlannedTicket =By.xpath("(//span[normalize-space()='Actors'])[1]");
private By SeeServiceLevelsInPlannedTicket =By.xpath("(//span[normalize-space()='Service levels'])[1]");
private By SeeLinkedTicketPlannedTicket =By.xpath("(//button[@data-bs-target='#linked_tickets'])[1]");
private By ClickAnswerPlannedTicket =By.xpath("(//button[contains(@class,'btn btn-primary answer-action mb-2')])[1]");
private By ClickAnswerDescriptionofPlannedTicket =By.xpath("(//div[@class='tox-sidebar-wrap'])[1]");
private By SelectNumberDescriptionOfAnswerInPlannedTicket =By.xpath("(//*[name()='svg'])[10]");
private By ClickAddOfAnswerinPlannedTicket =By.xpath("(//button[@name='add'])[1]");
private By ClickOnTimeFilterOfPlannedTicket =By.xpath("(//i[@class='ti ti-filter'])[1]");
private By SelectTimeLineFilterOfPlannedTicket =By.xpath("(//input[@id='timeline-filter-documents'])[1]");
private By ClickOnStatisticsinPlannedTicket =By.xpath("(//a[normalize-space()='Statistics'])[1]");
private By ClickOnApprovalInPlannedTicket =By.xpath("(//a[@title='Approvals 1'])[1]");
private By ClickOnKnowledgeBaseInPlannedTicket =By.xpath("(//a[normalize-space()='Knowledge base'])[1]");
private By ClickOnItemInPlannedTicket =By.xpath("(//a[normalize-space()='Items'])[1]");
private By ClickOnAllInPlannedTicket =By.xpath("(//a[normalize-space()='All'])[1]");
private By ClickSearchNewTicketInPlannedTicket =By.xpath("(//a[@title='Search'])[1]");
private By ClickSelectTheSearchNewTicketInPlannedTicket =By.xpath("(//span[@role='presentation'])[6]");
private By SelectSearchNewTicketInPlannedTicket =By.xpath("(//li[@role='option'])[1]");
private By AgainClickSearchNewTicketInPlannedTicket =By.xpath("(//button[@name='search'])[1]");
private By ClickOnListInPlannedTicket =By.xpath("(//a[@title='Lists'])[1]");
private By ClosePanelInPlannedTicket =By.xpath("(//button[@class='btn btn-sm btn-icon btn-ghost-secondary ms-1 close-saved-searches-panel'])[1]");
private By AddRuleInPlannedTicket =By.xpath("(//button[@class='btn btn-sm btn-outline-secondary me-1'])[1]");
private By ClickRuleStatusInPlannedTicket =By.xpath("(//span[@role='presentation'])[4]");
private By SelectRuleStatusInPlannedTicket =By.xpath("(//li[@role='option'])[6]");
private By DeleteRuleInPlannedTicket =By.xpath("(//button[@class='btn btn-sm btn-icon btn-ghost-secondary remove-search-criteria'])[1]");
private By AddGlobalRuleInPlannedTicket =By.xpath("(//button[@class='btn btn-sm btn-outline-secondary me-1'])[2]");
private By ClickGlobalRuleStatusInPlannedTicket =By.xpath("(//span[@role='presentation'])[4]");
private By SelectGlobalRuleStatusInPlannedTicket =By.xpath("(//li[@role='option'])[6]");
private By DeleteGlobalRuleInPlannedTicket =By.xpath("(//i[@title='Delete a global rule'])[1]");
private By AddGroupInPlannedTicket =By.xpath("(//button[@class='btn btn-sm btn-outline-secondary me-1'])[3]");
private By ClickGroupStatusInPlannedTicket =By.xpath("(//span[@class='select2-selection__rendered'])[9]");
private By SelectGroupInPlannedTicket =By.xpath("(//li[@role='option'])[6]");
private By DeleteGroupInPlannedTicket =By.xpath("(//button[@class='btn btn-sm btn-icon btn-ghost-secondary remove-search-criteria'])[1]");
private By ClickSaveCurrentSearchInPlannedTicket =By.xpath("(//a[@title='Save current search'])[1]");
private By EnterNameOfSaveCurrentSearchInPlannedTicket =By.xpath("(//input[@name='name'])[1]");
private By ClickAddSaveCurrenySearchInPlannedTicket =By.xpath("(//button[@name='add'])[1]");
private By ClickShowAsMapInPlannedTicket =By.xpath("(//input[@class='form-check-input ms-0 me-1 mt-0'])[1]");
private By ClickShowAsTrasBinInPlannedTicket =By.xpath("(//input[@class='form-check-input ms-0 me-1 mt-0'])[2]");
private By ClickShowToggleSearchInPlannedTicket =By.xpath("(//input[@class='form-check-input ms-0 me-1 mt-0 fold-search'])[1]");
private By ClickRowAndPageOfPlannedTicket =By.xpath("(//select[@class='form-select form-select-sm mx-1 d-inline-block w-auto search-limit-dropdown'])[1]");
private By SelectRowandPageOfPlannedTicket =By.xpath("(//option[@value='5'])[2]");









    // Constructor to initialize driver
    public ticketselfservice(WebDriver driver) {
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
    public void clickonTheProcessingTicket() {
        WebElement PROCESSINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickProcessingTicket));
        PROCESSINGTICKET.click();
    }
    public void SeeTheProcessingTicket() {
        WebElement SEEPROCESSINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SeeProcessingTicket));
        SEEPROCESSINGTICKET.click();
    }
    public void SeeTheProcessingTicketDetails() {
        WebElement SEEPROCESSINGTICKETDETAILS = wait.until(ExpectedConditions.visibilityOfElementLocated(SeeProcessingTicketDetails));
        SEEPROCESSINGTICKETDETAILS.click();
    }
    public void ClickOnAnswerTheProcessingTicket() {
        WebElement CLICKANSWERPROCESSINGTICKET = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAnswerProcessingTicket));
        CLICKANSWERPROCESSINGTICKET.click();
    }
    public void ClickOnTheAnswerTheDescriptioninProcessingTicket() {
        WebElement CLICKANSWERDESCRIPTIONPROCESSINGTICKET = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAnswerDescriptionofProcessingTicket));
        CLICKANSWERDESCRIPTIONPROCESSINGTICKET.click();
    }
    public void SelectTheNumberDescriptionOfAnswerinProcessingTicket() {
        WebElement  SELECTNUMBERDESCRIPTIONOFANSWERINPROCESSINGTICKET = wait.until(ExpectedConditions.visibilityOfElementLocated(SelectNumberDescriptionOfAnswerInProcessingTicket));
        SELECTNUMBERDESCRIPTIONOFANSWERINPROCESSINGTICKET.click();
    }
    public void ClickAddOfAnswerinProcessingTicket() {
        WebElement  CLICKADDOFANSWERINPROCESSINGTICKET = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAddOfAnswerinProcessingTicket));
        CLICKADDOFANSWERINPROCESSINGTICKET.click();
    }
    public void ClickOnTheTimelineFilterOfProcessingTicket() {
        WebElement  CLICKTIMELINEFILTEROFPROCESSINGTICKET = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnTimeFilterOfProcessingTicket));
        CLICKTIMELINEFILTEROFPROCESSINGTICKET.click();
    }
    public void SelectTheTimelineFilterOfProcessingTicket() {
        WebElement  SELECTTIMELINEFILTEROFPROCESSINGTICKET = wait.until(ExpectedConditions.visibilityOfElementLocated(SelectTimeLineFilterOfProcessingTicket));
        SELECTTIMELINEFILTEROFPROCESSINGTICKET.click();
    }
    public void ClickOnTheActorOfProcessingTicket() {
        WebElement  CLICKACTOROFPROCESSINGTICKET = wait.until(ExpectedConditions.visibilityOfElementLocated(SeeActorOfProcessingTicket));
        CLICKACTOROFPROCESSINGTICKET.click();
    }
    public void ClickOnTheServiceLevelOfProcessingTicket() {
        WebElement  CLICKSSERVICELEVELOFPROCESSINGTICKET = wait.until(ExpectedConditions.visibilityOfElementLocated(SeeTheServiceLevelsOfProcessingTicket));
        CLICKSSERVICELEVELOFPROCESSINGTICKET.click();
    }
    public void ClickOnTheLinkedTicketsOfProcessingTicket() {
        WebElement  CLICKLINKEDTICKETSOFPROCESSINGTICKET = wait.until(ExpectedConditions.visibilityOfElementLocated(SeeTheLinkedTicketOfProcessingTicket));
        CLICKLINKEDTICKETSOFPROCESSINGTICKET.click();
    }
    public void ClickOnTheStatisticsinProcessingTicket() {
        WebElement  CLICKONTHESTATISTICSINPROCESSINGTICKET = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnStatisticsinProcessingTicket));
        CLICKONTHESTATISTICSINPROCESSINGTICKET.click();
    }
    public void ClickOnTheApprovalinProcessingTicket() {
        WebElement  CLICKONTHEAPPROVALINPROCESSINGTICKET = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnApprovalInProcessingTicket));
        CLICKONTHEAPPROVALINPROCESSINGTICKET.click();
    }
    public void ClickOnTheKnowledgeBaseinProcessingTicket() {
        WebElement  CLICKONTHEKNOWLEDGEINPROCESSINGTICKET = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnKnowledgeBaseInProcessingTicket));
        CLICKONTHEKNOWLEDGEINPROCESSINGTICKET.click();
    }
    public void ClickOnTheIteminProcessingTicket() {
        WebElement  CLICKONTHEITEMINPROCESSINGTICKET = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnItemInProcessingTicket));
        CLICKONTHEITEMINPROCESSINGTICKET.click();
    }
    public void ClickOnTheAllinProcessingTicket() {
        WebElement  CLICKONTHEALLINPROCESSINGTICKET = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnAllInProcessingTicket));
        CLICKONTHEALLINPROCESSINGTICKET.click();
    }
    public void ClickOnTheSearchNewTicketinProcessingTicket() {
        WebElement  CLICKSEARCHNEWTICKETINPROCESSINGTICKET = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSearchNewTicketInProcessingTicket));
        CLICKSEARCHNEWTICKETINPROCESSINGTICKET.click();
    }

    public void  ClickOnTheSelectTheSearchNewTicketInProcessingTicket() {
        WebElement  CLICKSELECTSEARCHNEWINPROCESSINGTICKE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSelectTheSearchNewTicketInProcessingTicket));
        CLICKSELECTSEARCHNEWINPROCESSINGTICKE.click();
    }
    public void  SelectTheeSearchNewTicketInProcessingTicket() {
        WebElement  SELECTTHEESEARCHNEWTICKETINPROCESSINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectSearchNewTicketInProcessingTicket));
        SELECTTHEESEARCHNEWTICKETINPROCESSINGTICKET.click();
    }
    public void AgainClickOnTheSearchNewTicketInProcessingTicket () {
        WebElement  AGAINCLICKONTHESEARCHNEWTICKETINPROCESSINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(AgainClickSearchNewTicketInProcessingTicket));
        AGAINCLICKONTHESEARCHNEWTICKETINPROCESSINGTICKET.click();
    }
    public void  ClickOnTheListInProcessingTicket() {
        WebElement  CLICKLISTINPROCESSINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnListInProcessingTicket));
        CLICKLISTINPROCESSINGTICKET.click();
    }
    public void  ClickOnClosePanelInProcessingTicket() {
        WebElement  CLOSEPANELINPROCESSINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClosePanelInProcessingTicket));
        CLOSEPANELINPROCESSINGTICKET.click();
    }
    public void  ClickOnAddRuleInProcessingTicket() {
        WebElement  ADDRULEINPROCESSINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(AddRuleInProcessingTicket));
        ADDRULEINPROCESSINGTICKET.click();
    }
    public void  ClickOnTheRuleStatusInProcessingTicket() {
        WebElement  CLICKRULESTATUSINPROCESSINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickRuleStatusInProcessingTicket));
        CLICKRULESTATUSINPROCESSINGTICKET.click();
    }
    public void SelectRuleStatusInProcessingTicket () {
        WebElement  SELECTRULESTATUSINPROCESSINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectRuleStatusInProcessingTicket));
        SELECTRULESTATUSINPROCESSINGTICKET.click();
    }
    public void DeleteTheRuleInProcessingTicket () {
        WebElement  DELETERULEINPROCESSINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(DeleteRuleInProcessingTicket));
        DELETERULEINPROCESSINGTICKET.click();
    }
    public void AddTheGlobalTheRuleInProcessingTicket () {
        WebElement  ADDGLOBALRULEINPROCESSINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(AddGlobalRuleInProcessingTicket));
        ADDGLOBALRULEINPROCESSINGTICKET.click();
    }
    public void ClickTheGlobalTheRuleStatusInProcessingTicket () {
        WebElement  CLICKGLOBALRULESTATUSINPROCESSINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickGlobalRuleStatusInProcessingTicket));
        CLICKGLOBALRULESTATUSINPROCESSINGTICKET.click();
    }
    public void SelectTheGlobalTheRuleStatusInProcessingTicket () {
        WebElement  SELECTGLOBALRULESTATUSINPROCESSINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectGlobalRuleStatusInProcessingTicket));
        SELECTGLOBALRULESTATUSINPROCESSINGTICKET.click();
    }
    public void DeleteTheGlobalTheRuleInProcessingTicket () {
        WebElement  DELETEGLOBALRULESTATUSINPROCESSINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(DeleteGlobalRuleInProcessingTicket));
        DELETEGLOBALRULESTATUSINPROCESSINGTICKET.click();
    }

    public void AddTheGroupInProcessingTicket() {
        WebElement  ADDGROUPINPROCESSINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(AddGroupInProcessingTicket));
        ADDGROUPINPROCESSINGTICKET.click();
    }

    public void ClickOnTheGroupStatusInProcessingTicket () {
        WebElement  CLICKONTHEGROUPSTATUSINPROCESSINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickGroupStatusInProcessingTicket));
        CLICKONTHEGROUPSTATUSINPROCESSINGTICKET.click();
    }
    public void SelectTheGroupStatusInProcessingTicket () {
        WebElement  SELECTTHEGROUPSTATUSINPROCESSINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectGroupInProcessingTicket));
        SELECTTHEGROUPSTATUSINPROCESSINGTICKET.click();
    }
    public void DeleteTheGroupInProcessingTicket () {
        WebElement  DELETETHEGROUPINPROCESSINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(DeleteGroupInProcessingTicket));
        DELETETHEGROUPINPROCESSINGTICKET.click();
    }
    public void  ClickOnTheSaveCurrentSearchInProcessingTicket () {
        WebElement  CLICKAVECURRENTSEARCHINPROCESSINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSaveCurrentSearchInProcessingTicket));
        CLICKAVECURRENTSEARCHINPROCESSINGTICKET.click();
    }
    public void  EnterTheNameOfSaveCurrentSearchInProcessingTicket (String EnterNSaveCurrentSearchInProcessingTicket) {
        WebElement  ENTERNAMEOFSAVECURRENTSEARCHINPROCESSINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterNameOfSaveCurrentSearchInProcessingTicket));
        ENTERNAMEOFSAVECURRENTSEARCHINPROCESSINGTICKET.sendKeys(EnterNSaveCurrentSearchInProcessingTicket);
    }
    public void  ClickOnTheAddSaveCurrentSearchInProcessingTicket () {
        WebElement  ADDSAVECURRENTSEARCHINPROCESSINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAddSaveCurrenySearchInProcessingTicket));
        ADDSAVECURRENTSEARCHINPROCESSINGTICKET.click();
    }
    public void  ClickOnTheBlankInProcessingTicket () {
        WebElement  CLICKBLANKINPROCESSINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickBlankInProcessingTicket));
        CLICKBLANKINPROCESSINGTICKET.click();
    }
    public void ClickOnTheShowAsMapInProcessingTicket() {
        WebElement  CLICKSHOWASMAPINPROCESSINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickShowAsMapInProcessingTicket));
        CLICKSHOWASMAPINPROCESSINGTICKET.click();
    }
    public void ClickOnTheTrasBinInProcessingTicket() {
        WebElement  CLICKSHOWTRASBININPROCESSINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickShowAsTrasBinInProcessingTicket));
        CLICKSHOWTRASBININPROCESSINGTICKET.click();
    }
    public void ClickOnTheShowToggleSearchInProcessingTicket() {
        WebElement  CLICKSHOWTOGGLESEARCHINPROCESSINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickShowToggleSearchInProcessingTicket));
        CLICKSHOWTOGGLESEARCHINPROCESSINGTICKET.click();
    }
    public void ClickOnTheRowandPageInProcessingTicket() {
        WebElement  CLICKROWANDPAGEINPROCESSINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickRowAndPageOfProcessingTicket));
        CLICKROWANDPAGEINPROCESSINGTICKET.click();
    }
    public void SelectTheRowandPageInProcessingTicket() {
        WebElement  SELECTROWANDPAGEINPROCESSINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectRowandPageOfProcessingTicket));
        SELECTROWANDPAGEINPROCESSINGTICKET.click();
    }
    public void ClickOnThePlannedTicket() {
        WebElement  CLICKONPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickPlannedTicket));
        CLICKONPLANNEDTICKET.click();
    }
    public void ClickOnTheBlankInPlannedTicket() {
        WebElement  CLICKONBLANKPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickBlankInPlannedTicket));
        CLICKONBLANKPLANNEDTICKET.click();
    }
    public void SeeTheInPlannedTicket() {
        WebElement  SEEPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SeePlannedTicket));
        SEEPLANNEDTICKET.click();
    }
    public void SeeTTheTicketDetailInPlannedTicket() {
        WebElement  SEETICKETDETAILSINPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSeeTicketDetailsInPlannedTicket));
        SEETICKETDETAILSINPLANNEDTICKET.click();
    }
    public void SeeTTheActorsInPlannedTicket() {
        WebElement  SEEACTORSINPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SeeActorsInPlannedTicket));
        SEEACTORSINPLANNEDTICKET.click();
    }
    public void SeeTTheServiceLevelsInPlannedTicket() {
        WebElement  SEESERVICELEVELINPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SeeServiceLevelsInPlannedTicket));
        SEESERVICELEVELINPLANNEDTICKET.click();
    }
    public void SeeTTheLinkedTicketInPlannedTicket() {
        WebElement  SEELINKEDTICKETINPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SeeLinkedTicketPlannedTicket));
        SEELINKEDTICKETINPLANNEDTICKET.click();
    }
    public void ClickAnswerInPlannedTicket() {
        WebElement  CLICKANSWERINPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAnswerPlannedTicket));
        CLICKANSWERINPLANNEDTICKET.click();
    }
    public void ClickAnswerDescriptionofPlannedTicket()
    {
        WebElement  ANSWERDESCRIPTIONINPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAnswerDescriptionofPlannedTicket));
        ANSWERDESCRIPTIONINPLANNEDTICKET.click();
    }
    public void SelectNumberDescriptionOfAnswerInPlannedTicket()
    {
        WebElement  NUMBERDESCRIPTIONOFANSWERINPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectNumberDescriptionOfAnswerInPlannedTicket));
        NUMBERDESCRIPTIONOFANSWERINPLANNEDTICKET.click();
    }
    public void ClickAddOfAnswerinPlannedTicket()
    {
        WebElement  ADDOFANSWERINPROCESSINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAddOfAnswerinPlannedTicket));
        ADDOFANSWERINPROCESSINGTICKET.click();
    }
    public void ClickOnTimeLineFilterinPlannedTicket()
    {
        WebElement  CLICKTIMELINEFILTERINPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnTimeFilterOfPlannedTicket));
        CLICKTIMELINEFILTERINPLANNEDTICKET.click();
    }
    public void SelectTheTimeLineFilterinPlannedTicket()
    {
        WebElement  SELECTTIMEFILTERINPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectTimeLineFilterOfPlannedTicket));
        SELECTTIMEFILTERINPLANNEDTICKET.click();
    }
    public void ClickOnTheStatisticsInPlannedTicket()
    {
        WebElement  CLICKSTATISTICSINPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnStatisticsinPlannedTicket));
        CLICKSTATISTICSINPLANNEDTICKET.click();
    }
    public void ClickOnTheApprovalInPlannedTicket()
    {
        WebElement  CLICKAPPROVALINPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnApprovalInPlannedTicket));
        CLICKAPPROVALINPLANNEDTICKET.click();
    }
    public void ClickOnTheKnowledgeBaseInPlannedTicket()
    {
        WebElement  CLICKKNOWLEDGEBASEINPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnKnowledgeBaseInPlannedTicket));
        CLICKKNOWLEDGEBASEINPLANNEDTICKET.click();
    }
    public void ClickOnTheItemInPlannedTicket()
    {
        WebElement  CLICKITEMINPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnItemInPlannedTicket));
        CLICKITEMINPLANNEDTICKET.click();
    }
    public void ClickOnTheAllInPlannedTicket()
    {
        WebElement  CLICKALLINPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnAllInPlannedTicket));
        CLICKALLINPLANNEDTICKET.click();
    }
    public void ClickOnTheSearchNewTicketinPlannedTicket() {
        WebElement  CLICKSEARCHNEWTICKETINPLANNEDTICKET = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSearchNewTicketInPlannedTicket));
        CLICKSEARCHNEWTICKETINPLANNEDTICKET.click();
    }

    public void  ClickOnTheSelectTheSearchNewTicketInPlannedTicket() {
        WebElement  CLICKSELECTSEARCHNEWINPLANNEDTICKE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSelectTheSearchNewTicketInPlannedTicket));
        CLICKSELECTSEARCHNEWINPLANNEDTICKE.click();
    }
    public void  SelectTheeSearchNewTicketInPlannedTicket() {
        WebElement  SELECTTHEESEARCHNEWTICKETINPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectSearchNewTicketInPlannedTicket));
        SELECTTHEESEARCHNEWTICKETINPLANNEDTICKET.click();
    }
    public void AgainClickOnTheSearchNewTicketInPlannedTicket () {
        WebElement  AGAINCLICKONTHESEARCHNEWTICKETINPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(AgainClickSearchNewTicketInPlannedTicket));
        AGAINCLICKONTHESEARCHNEWTICKETINPLANNEDTICKET.click();
    }
    public void  ClickOnTheListInPlannedTicket() {
        WebElement  CLICKLISTINPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnListInPlannedTicket));
        CLICKLISTINPLANNEDTICKET.click();
    }
    public void  ClickOnClosePanelInPlannedTicket() {
        WebElement  CLOSEPANELINPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClosePanelInPlannedTicket));
        CLOSEPANELINPLANNEDTICKET.click();
    }
    public void  ClickOnAddRuleInPlannedTicket() {
        WebElement  ADDRULEINPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(AddRuleInPlannedTicket));
        ADDRULEINPLANNEDTICKET.click();
    }
    public void  ClickOnTheRuleStatusInPlannedTicket() {
        WebElement  CLICKRULESTATUSINPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickRuleStatusInPlannedTicket));
        CLICKRULESTATUSINPLANNEDTICKET.click();
    }
    public void SelectRuleStatusInPlannedTicket () {
        WebElement  SELECTRULESTATUSINPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectRuleStatusInPlannedTicket));
        SELECTRULESTATUSINPLANNEDTICKET.click();
    }
    public void DeleteTheRuleInPlannedTicket () {
        WebElement  DELETERULEINPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(DeleteRuleInPlannedTicket));
        DELETERULEINPLANNEDTICKET.click();
    }
    public void AddTheGlobalTheRuleInPlannedTicket () {
        WebElement  ADDGLOBALRULEINPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(AddGlobalRuleInPlannedTicket));
        ADDGLOBALRULEINPLANNEDTICKET.click();
    }
    public void ClickTheGlobalTheRuleStatusInPlannedTicket () {
        WebElement  CLICKGLOBALRULESTATUSINPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickGlobalRuleStatusInPlannedTicket));
            CLICKGLOBALRULESTATUSINPLANNEDTICKET.click();
    }
    public void SelectTheGlobalTheRuleStatusInPlannedTicket () {
        WebElement  SELECTGLOBALRULESTATUSINPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectGlobalRuleStatusInPlannedTicket));
        SELECTGLOBALRULESTATUSINPLANNEDTICKET.click();
    }
    public void DeleteTheGlobalTheRuleInPlannedTicket () {
        WebElement  DELETEGLOBALRULESTATUSINPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(DeleteGlobalRuleInPlannedTicket));
        DELETEGLOBALRULESTATUSINPLANNEDTICKET.click();
    }
    public void AddTheGroupInPlannedTicket() {
        WebElement  ADDGROUPINPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(AddGroupInPlannedTicket));
        ADDGROUPINPLANNEDTICKET.click();
    }
    public void ClickOnTheGroupStatusInPlannedTicket () {
        WebElement  CLICKONTHEGROUPSTATUSINPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickGroupStatusInPlannedTicket));
        CLICKONTHEGROUPSTATUSINPLANNEDTICKET.click();
    }
    public void SelectTheGroupStatusInPlannedTicket () {
        WebElement  SELECTTHEGROUPSTATUSINPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectGroupInPlannedTicket));
        SELECTTHEGROUPSTATUSINPLANNEDTICKET.click();
    }
    public void DeleteTheGroupInPlannedTicket () {
        WebElement  DELETETHEGROUPINPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(DeleteGroupInPlannedTicket));
        DELETETHEGROUPINPLANNEDTICKET.click();
    }
    public void  ClickOnTheSaveCurrentSearchInPlannedTicket () {
        WebElement  CLICKAVECURRENTSEARCHINPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSaveCurrentSearchInPlannedTicket));
        CLICKAVECURRENTSEARCHINPLANNEDTICKET.click();
    }
    public void  EnterTheNameOfSaveCurrentSearchInPlannedTicket (String EnterNSaveCurrentSearchInPlannedTicket) {
        WebElement  ENTERNAMEOFSAVECURRENTSEARCHINPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterNameOfSaveCurrentSearchInPlannedTicket));
        ENTERNAMEOFSAVECURRENTSEARCHINPLANNEDTICKET.sendKeys(EnterNSaveCurrentSearchInPlannedTicket);
    }
    public void  ClickOnTheAddSaveCurrentSearchInPlannedTicket () {
        WebElement  ADDSAVECURRENTSEARCHINPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAddSaveCurrenySearchInPlannedTicket));
        ADDSAVECURRENTSEARCHINPLANNEDTICKET.click();
    }
    public void ClickOnTheShowAsMapInPlannedTicket() {
        WebElement  CLICKSHOWASMAPINPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickShowAsMapInPlannedTicket));
        CLICKSHOWASMAPINPLANNEDTICKET.click();
    }
    public void ClickOnTheTrasBinInPlannedTicket() {
        WebElement  CLICKSHOWTRASBININPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickShowAsTrasBinInPlannedTicket));
        CLICKSHOWTRASBININPLANNEDTICKET.click();
    }
    public void ClickOnTheShowToggleSearchInPlannedTicket() {
        WebElement  CLICKSHOWTOGGLESEARCHINPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickShowToggleSearchInPlannedTicket));
        CLICKSHOWTOGGLESEARCHINPLANNEDTICKET.click();
    }
    public void ClickOnTheRowandPageInPlannedTicket() {
        WebElement  CLICKROWANDPAGEINPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickRowAndPageOfPlannedTicket));
        CLICKROWANDPAGEINPLANNEDTICKET.click();
    }
    public void SelectTheRowandPageInPlannedTicket() {
        WebElement  SELECTROWANDPAGEINPLANNEDTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectRowandPageOfPlannedTicket));
        SELECTROWANDPAGEINPLANNEDTICKET.click();
    }









}
