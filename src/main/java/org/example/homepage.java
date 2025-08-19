package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class homepage {



    private WebDriver driver;
    private WebDriverWait wait;

    // Define locators
    private By usernameField = By.xpath("(//input[@class='form-control'])[1]");
    private By passwordField = By.xpath("(//input[@class='form-control'])[2]");
    private By Login = By.xpath("//button[@class='btn btn-primary w-100']");
    private By ClickHH =By.xpath("(//a[contains(@class,'nav-link d-flex lh-1 text-reset p-1 dropdown-toggle user-menu-dropdown-toggle')])[2]");
    private By Profile =By.xpath("(//div[contains(@class,'dropdown dropstart')])[3]");
    private By ChangeProfile =By.xpath("(//a[contains(@class,'dropdown-item')][normalize-space()='Self-Service'])[2]");
private By ClickHome =By.xpath("//span[text()='Home']");
    private By ClickSave =By.xpath("(//input[@name='update'])[1]");

    private By ClickMySettings =By.xpath("(//a[@title='My settings'][normalize-space()='My settings'])[2]");
    private By ClickDefaultprofile =By.xpath("(//span[@role='combobox'])[5]");
    private By SelectDefaultProfile =By.xpath("(//li[@role='option'])[2]");

    private By ClickCreateTicket =By.xpath("//span[contains(text(),'Create a ticket')]");
private By ClickType =By.xpath("(//span[@role='presentation'])[3]");
private By SelectType =By.xpath("(//li[@role='option'])[2]");
private By ClickCategory =By.xpath("(//span[@role='presentation'])[4]");
private By SelectCategory =By.xpath("(//li[@role='option'])[6]");
private By ClickWatcher =By.xpath("(//ul[@class='select2-selection__rendered'])[1]");
private By SelectWatcher =By.xpath("(//li[@role='option'])[17]");
private By ClickLocation =By.xpath("(//span[contains(@role,'combobox')])[8]");
private By SelectLocation =By.xpath("(//li[@role='option'])[4]");
private By EnterTitle =By.xpath("//input[@class='form-control ']");
private By EnterDescription =By.xpath("(//div[contains(@class,'field-container')])[8]");
private By ClickEmoji =By.xpath("(//*[name()='svg'])[7]");
private By ClickOnSubmit =By.xpath("(//span[normalize-space()='Submit message'])[1]");
private By ClickOK =By.xpath("//button[@class='btn btn-secondary']");
//WaitingTicketForApproval
private By ClickTicketWaiting =By.xpath("(//span[normalize-space()='Tickets waiting for your approval'])[1]");
private By ClickBlank =By.xpath("(//a[@aria-label='Blank'])[1]");
private By ClickOnTicket =By.xpath("(//a[@id='Ticket186'])[1]");
private By ClickAnswer =By.xpath("(//button[@class='btn btn-primary answer-action mb-2 '])[1]");
private By ClickAnswerDescription =By.xpath("(//div[contains(@class,'tox-editor-container')])[1]");
private By EnterNumberAnswer =By.xpath("(//*[name()='svg'])[10]");
private By ClickAdd =By.xpath("(//button[@name='add'])[1]");
private By ClickTimeLineFilter =By.xpath("(//button[@class='btn btn-icon btn-ghost-secondary open-timeline-filter-popover'])[1]");
private By SelectTimelineFilter =By.xpath("(//input[@id='timeline-filter-description'])[1]");
private By ClickStatistics =By.xpath("(//a[normalize-space()='Statistics'])[1]");
private By ClickApprovals =By.xpath("(//a[normalize-space()='Approvals'])[1]");
    private By ClickKnowledgebase =By.xpath("(//a[normalize-space()='Knowledge base'])[1]");
    private By ClickItem =By.xpath("(//a[normalize-space()='Items'])[1]");
    private By ClickAll =By.xpath("(//a[normalize-space()='All'])[1]");
private By SearchWaitingApproval =By.xpath("(//a[@title='Search'])[1]");
private By ClickSearchTicketWaitingApproval =By.xpath("(//span[@role='presentation'])[6]");
    private By SelectSearchTicketWaitingApproval =By.xpath("(//li[@role='option'])[1]");
    private By AgainClickSearchWaitingApproval =By.xpath("(//button[@name='search'])[1]");
private By ClickListOfwaitingTicket =By.xpath("(//a[@title='Lists'])[1]");
private By ClickClosePanel =By.xpath("(//button[@class='btn btn-sm btn-icon btn-ghost-secondary ms-1 close-saved-searches-panel'])[1]");
private By ClickAddRule =By.xpath("(//button[@class='btn btn-sm btn-outline-secondary me-1'])[1]");
private By DeleteRule =By.xpath("(//button[@type='button'])[7]");
private By AddGlobalRule =By.xpath("(//button[@class='btn btn-sm btn-outline-secondary me-1'])[2]");
private By DeleteGlobalRule =By.xpath("(//button[@type='button'])[7]");
private By AddGroup =By.xpath("(//button[@class='btn btn-sm btn-outline-secondary me-1'])[3]");
private By DeleteGRoup =By.xpath("(//button[@type='button'])[7]");
private By ClickSaveCurrentSearch =By.xpath("(//a[@title='Save current search'])[1]");
private By EnterNameSave =By.xpath("(//input[@name='name'])[1]");
private By ClickAddSave =By.xpath("(//button[@name='add'])[1]");
private By ClickShowAsMap =By.xpath("(//input[@class='form-check-input ms-0 me-1 mt-0'])[1]");
private By ClickShowTrasbin =By.xpath("(//input[@class='form-check-input ms-0 me-1 mt-0'])[2]");
    private By ClickShowToggleSearchFilter =By.xpath("//input[@class='form-check-input ms-0 me-1 mt-0 fold-search']");
private By ClickRowAndPage =By.xpath("(//select[@class='form-select form-select-sm mx-1 d-inline-block w-auto search-limit-dropdown'])[1]");
private By SelectRowandPage =By.xpath("(//option[@value='5'])[2]");
//NewTicket
private By ClickNewTicket =By.xpath("(//span[normalize-space()='New'])[1]");
private By ClickSeeNewT =By.xpath("(//a[@id='Ticket185'])[1]");
private By ClickAnswerNewTicket =By.xpath("(//button[@class='btn btn-primary answer-action mb-2 '])[1]");
private By ClickAnsNewTDescription =By.xpath("(//div[@class='tox-sidebar-wrap'])[1]");
private By SelectNumberAnsNewTDescription =By.xpath("(//*[name()='svg'])[10]");
private By ClickAddAnswerNewticket =By.xpath("(//button[@name='add'])[1]");
private By ClickSeeDeatilsNewTicket =By.xpath("(//button[@data-bs-target='#item-main'])[1]");
private By ClickSeeNewTicketActors =By.xpath("(//span[normalize-space()='Actors'])[1]");
private By ClickServiceLevelOfNewTicket =By.xpath("(//span[normalize-space()='Service levels'])[1]");
private By ClickLinkedTicketOfNewTicket =By.xpath("(//span[normalize-space()='Linked tickets'])[1]");
private By ClickTimelineFilterforNewTicket =By.xpath("(//i[@class='ti ti-filter'])[1]");
private By SelectTimelinFilterForNewTicket =By.xpath("(//input[@id='timeline-filter-documents'])[1]");
private By ClickStatisticsOfNewTicket =By.xpath("(//a[normalize-space()='Statistics'])[1]");
private By ClickApprovalofNewTicket =By.xpath("(//a[normalize-space()='Approvals'])[1]");
private By ClickKnowledgeBaseofNewTicket =By.xpath("(//a[normalize-space()='Knowledge base'])[1]");
private By ClickItemofNewTicket =By.xpath("(//a[normalize-space()='Items'])[1]");
private By ClickAllofNewTicket =By.xpath("(//a[normalize-space()='All'])[1]");
private By SearchNewTicket =By.xpath("(//a[@title='Search'])[1]");
private By ClickSearchNewTicketStatus =By.xpath("(//span[@role='presentation'])[6]");
private By SelectSearchNewTicketStatus =By.xpath("(//li[@role='option'])[1]");
private By AgainSearchNewTicket =By.xpath("(//button[@name='search'])[1]");
private By ClickListOfNewTicket =By.xpath("(//a[@title='Lists'])[1]");
private By CloseThePanelOfNewTicket =By.xpath("(//button[@class='btn btn-sm btn-icon btn-ghost-secondary ms-1 close-saved-searches-panel'])[1]");
private By ClickAddRuleOfNewTicket =By.xpath("(//button[@class='btn btn-sm btn-outline-secondary me-1'])[1]");
private By ClickSelectRuleOfNewTicket =By.xpath("(//span[@role='presentation'])[4]");
private By SelectRuleofNewTicket =By.xpath("(//li[@role='option'])[3]");
private By DeleteRuleForNewTicket =By.xpath("(//button[@class='btn btn-sm btn-icon btn-ghost-secondary remove-search-criteria'])[1]");
private By ClickAddGlobalRuleOfNewTicket =By.xpath("(//button[@class='btn btn-sm btn-outline-secondary me-1'])[2]");
private By ClickSelectGlobalRuleOfNewTicket =By.xpath("(//span[@role='presentation'])[4]");
private By SelectGlobalRuleOfNewTicket =By.xpath("(//li[@role='option'])[2]");
private By DeleteTheGlobalRuleOfNewTicket =By.xpath("(//button[@class='btn btn-sm btn-icon btn-ghost-secondary remove-search-criteria'])[1]");
private By AddGroupOfNewTicket =By.xpath("(//button[@class='btn btn-sm btn-outline-secondary me-1'])[3]");
private By ClickSelectGroupOfNewTicket =By.xpath("(//span[@role='presentation'])[5]");
private By SelectGroupOfNewTicket =By.xpath("(//li[@role='option'])[1]");
private By SaveCurrentSearchOfNewTicket =By.xpath("(//a[@title='Save current search'])[1]");
private By EnterTheNameSaveCurrentSearchOfNewTicket =By.xpath("(//input[@name='name'])[1]");
private By AddTheSaveCurrentSearchOfNewTicket =By.xpath("(//button[@name='add'])[1]");
private By ClickBlankOfNewTicket =By.xpath("(//a[@aria-label='Blank'])[1]");
private By ShowAsMapOfNewTicket =By.xpath("(//input[@class='form-check-input ms-0 me-1 mt-0'])[1]");
private By ShowTheTrasbinOfNewTicket =By.xpath("(//input[@class='form-check-input ms-0 me-1 mt-0'])[2]");
private By ShowTheToggleSearchFilterOfNewTicket =By.xpath("(//input[@class='form-check-input ms-0 me-1 mt-0 fold-search'])[1]");

    private By ClickRowAndPageOfNewTicket =By.xpath("(//select[@class='form-select form-select-sm mx-1 d-inline-block w-auto search-limit-dropdown'])[1]");
    private By SelectRowandPageOfNewTicket =By.xpath("(//option[@value='5'])[2]");


    // Constructor to initialize driver
    public homepage(WebDriver driver) {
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


    public void clickonForgotPasword() {
        WebElement Forgot = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Forgot password?']")));
        //  driver.findElement(By.xpath("//a[text()='Forgot password?']"));
        Forgot.click();
    }

//
//
//    public void enterthecaptcha(String captcha) {
//        WebElement ENTERCAPTCHA = wait.until(ExpectedConditions.visibilityOfElementLocated(Captcha));
//        ENTERCAPTCHA.sendKeys(captcha);
//    }

    public void clickLogin() {
        WebElement loginclick = wait.until(ExpectedConditions.visibilityOfElementLocated(Login));
        loginclick.click();
    }
    public void ClickOnMySetting() {
        WebElement MYSETTINGS = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickMySettings));
        MYSETTINGS.click();
    }
    public void ClickOnTheSave() {
        WebElement SAVE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSave));
        SAVE.click();
    }
    public void ClickOnDeafaultProfile() {
        WebElement CLICKDEFAULTPROFILE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDefaultprofile));
        CLICKDEFAULTPROFILE.click();
    }
    public void SelectTheDeafaultProfile() {
        WebElement SELECTDEFAULTPROFILE= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectDefaultProfile));
        SELECTDEFAULTPROFILE.click();
    }

    public void clickontheHH() {
        WebElement CLICKHH = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickHH));
        CLICKHH.click();
    }

    public void clickontheProfile() {
        WebElement PROFILE = wait.until(ExpectedConditions.visibilityOfElementLocated(Profile));
        PROFILE.click();
    }
    public void clickChangeontheProfile() {
        WebElement CHANGEPROFILE = wait.until(ExpectedConditions.visibilityOfElementLocated(ChangeProfile));
        CHANGEPROFILE.click();
    }
    public void clickonTheHome() {
        WebElement HOME = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickHome));
        HOME.click();
    }
    public void clickonTheCreateTicket() {
        WebElement CREATETICKET = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickCreateTicket));
        CREATETICKET.click();
    }
    public void ClickOnTheType() {
        WebElement CLICKTYPE = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickType));
        CLICKTYPE.click();
    }
    public void SelectTheType() {
        WebElement SELECTTYPE = wait.until(ExpectedConditions.visibilityOfElementLocated(SelectType));
        SELECTTYPE.click();
    }
    public void ClickOnTheCategory() {
        WebElement CLICkCATEGORY= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickCategory));
        CLICkCATEGORY.click();
    }
    public void SelectTheCategory() {
        WebElement SELECTCATEGORY= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectCategory));
        SELECTCATEGORY.click();
    }
    public void ClickOnWatcher() {
        WebElement CLICKWATCHER= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickWatcher));
        CLICKWATCHER.click();
    }
    public void SelectOnWatcher() {
        WebElement SELECTWATCHER= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectWatcher));
        SELECTWATCHER.click();
    }
    public void ClickOnLocation() {
        WebElement CLICKLOCATION= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickLocation));
        CLICKLOCATION.click();
    }
    public void SelectOnLocation() {
        WebElement SELECTLOCATION= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectLocation));
        SELECTLOCATION.click();
    }
    public void EnterTheTitle(String ETitle) {
        WebElement ENTERTITLE= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterTitle));
        ENTERTITLE.sendKeys(ETitle);
    }

    public void EnterTheDescription() {
        WebElement ENTERDESCRIPTION = wait.until(ExpectedConditions.visibilityOfElementLocated(EnterDescription));
        ENTERDESCRIPTION.click();
    }

    public void ClickOnEmoji() {
        WebElement EMOJI= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickEmoji));
        EMOJI.click();
    }
    public void ClickOnSubmit() {
        WebElement SUBMIT= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnSubmit));
        SUBMIT.click();
    }
    public void ClickOnTheOK() {
        WebElement THEOK= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOK));
        THEOK.click();
    }
    public void ClickOnTheTickewaiting() {
        WebElement TICKETWAITING= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickTicketWaiting));
        TICKETWAITING.click();
    }
    public void ClickOnTheBlank() {
        WebElement BLANK= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickBlank));
        BLANK.click();
    }
    public void ClickOnTheTicket() {
        WebElement TICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnTicket));
        TICKET.click();
    }
    public void ClickOnTheAnswer() {
        WebElement ANSWER= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAnswer));
        ANSWER.click();
    }
    public void ClickOnTheAnswerDescription() {
        WebElement ANSWERDESCRIPTION= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAnswerDescription));
        ANSWERDESCRIPTION.click();
    }
    public void ClickOnTheEnterTheNumberAnswer() {
        WebElement ENTERNUMBERANSWER= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterNumberAnswer));
        ENTERNUMBERANSWER.click();
    }
    public void ClickOnTheADD() {
        WebElement CLICKADD= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAdd));
        CLICKADD.click();
    }
    public void ClickOnTheTimeLineFilter() {
        WebElement CLICKTIMELINEFILTER= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickTimeLineFilter));
        CLICKTIMELINEFILTER.click();
    }
    public void SelectTheTimeLineFilter() {
        WebElement SELECTTIMELINEFILTER= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectTimelineFilter));
        SELECTTIMELINEFILTER.click();
    }
    public void ClickOnTheStatistics() {
        WebElement CLICKSTATISTICS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickStatistics));
        CLICKSTATISTICS.click();
    }
    public void ClickOnTheApprovals() {
        WebElement CLICKAPPROVALS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickApprovals));
        CLICKAPPROVALS.click();
    }
    public void ClickOnTheKnowledgebase() {
        WebElement CLICKKNOWLEDGEBASE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickKnowledgebase));
        CLICKKNOWLEDGEBASE.click();
    }
    public void ClickOnTheItem() {
        WebElement CLICKITEM= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickItem));
        CLICKITEM.click();
    }
    public void ClickOnTheAll() {
        WebElement CLICKALL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAll));
        CLICKALL.click();
    }
    public void ClickOnTheSearchWaitingForApproval() {
        WebElement CLICKSEARCHAPPROVAL= wait.until(ExpectedConditions.visibilityOfElementLocated(SearchWaitingApproval));
        CLICKSEARCHAPPROVAL.click();
    }
    public void CClickOnTheSearchWaitingForApproval() {
        WebElement CLICKSEARCHSEARCHAPPROVAL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSearchTicketWaitingApproval));
        CLICKSEARCHSEARCHAPPROVAL.click();
    }
    public void     SelectTheSearchTicketWaitingApproval() {
        WebElement SELECTSEARCHWAITINGAPPROVAL= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectSearchTicketWaitingApproval));
        SELECTSEARCHWAITINGAPPROVAL.click();
    }
    public void  AgainClickOnTheSearchWaitingApproval()
    {
        WebElement AGAINCLICKONSEARCHWAITINGAPPROVAL= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectSearchTicketWaitingApproval));
        AGAINCLICKONSEARCHWAITINGAPPROVAL.click();
    }

    public void ClickOnTheListOfWaitingTicket() {
        WebElement LISTWAITINGTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickListOfwaitingTicket));
        LISTWAITINGTICKET.click();
    }
    public void ClickOnTheCloseThePanel() {
        WebElement CLOSEPANEL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickClosePanel));
        CLOSEPANEL.click();
    }
    public void ClickOnTheAddRule() {
        WebElement ADDRULE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAddRule));
        ADDRULE.click();
    }
    public void ClickOnTheDeleteAddRule() {
        WebElement DELETERULE= wait.until(ExpectedConditions.visibilityOfElementLocated(DeleteRule));
        DELETERULE.click();
    }
    public void ClickOnTheAddGlobalRule() {
        WebElement ADDGLOBALRULE= wait.until(ExpectedConditions.visibilityOfElementLocated(AddGlobalRule));
        ADDGLOBALRULE.click();
    }
    public void ClickOnTheDeleteGlobalRule() {
        WebElement DELETEGLOBALRULE= wait.until(ExpectedConditions.visibilityOfElementLocated(DeleteGlobalRule));
        DELETEGLOBALRULE.click();
    }
    public void ClickOnTheAddGroup() {
        WebElement ADDGROUP= wait.until(ExpectedConditions.visibilityOfElementLocated(AddGroup));
        ADDGROUP.click();
    }
    public void ClickOnTheDeleteGroup() {
        WebElement DELETEGROUP= wait.until(ExpectedConditions.visibilityOfElementLocated(DeleteGRoup));
        DELETEGROUP.click();
    }
    public void ClickOnTheSaveCurrentSearch() {
        WebElement SAVECURRENTSEARCH= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSaveCurrentSearch));
        SAVECURRENTSEARCH.click();
    }
    public void EnterTheNameSave(String ESaveName) {
        WebElement ENTERNAME= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterNameSave));
        ENTERNAME.sendKeys(ESaveName);
    }
    public void ClickOnTheAddSave() {
        WebElement CLICKADDSAVE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAddSave));
        CLICKADDSAVE.click();
    }
    public void ClickOnTheShowAsMap() {
        WebElement CLICKSHOWASMAP= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickShowAsMap));
        CLICKSHOWASMAP.click();
    }
    public void ClickOnTheShowTrasbin() {
        WebElement CLICKSHOWTRASBIN= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickShowTrasbin));
        CLICKSHOWTRASBIN.click();
    }
    public void ClickOnTheShowToggleFilter() {
        WebElement CLICKTOGGLEFILTER= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickShowToggleSearchFilter));
        CLICKTOGGLEFILTER.click();
    }
    public void ClickOnTheRowAndPage() {
        WebElement ROWANDPAGE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickRowAndPage));
        ROWANDPAGE.click();
    }
    public void SelectTheRowAndPage() {
        WebElement SELECTROWANDPAGE= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectRowandPage));
        SELECTROWANDPAGE.click();
    }
    public void ClickOnTheNewTicket() {
        WebElement CLICKNEWTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickNewTicket));
        CLICKNEWTICKET.click();
    }
    public void ClickSeeTheNewT() {
        WebElement SEENEWT= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSeeNewT));
        SEENEWT.click();
    }
    public void ClickOnTheAnswerNewTicket() {
        WebElement CLICKANSWERNEWTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAnswerNewTicket));
        CLICKANSWERNEWTICKET.click();
    }
    public void ClickOnTheAnswerNewTicketDescription() {
        WebElement CLICKANSWERNEWTICKETDESCRIPTION= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAnsNewTDescription));
        CLICKANSWERNEWTICKETDESCRIPTION.click();
    }
    public void SelectTheNumberAnsNewTDescription () {
        WebElement SELECTNUMBERNEWTICKETDESCRIPTION= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectNumberAnsNewTDescription));
        SELECTNUMBERNEWTICKETDESCRIPTION.click();
    }
    public void ClickOnTheAddAnswerNewticket () {
        WebElement CLICKADDANSWERNEWTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAddAnswerNewticket));
        CLICKADDANSWERNEWTICKET.click();
    }
    public void ClickOnTheSeeNewticketDetails () {
        WebElement CLICKONSEENEWTICKETDETAILS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSeeDeatilsNewTicket));
        CLICKONSEENEWTICKETDETAILS.click();
    }
    public void ClickTheSeeNewTicketActors () {
        WebElement CLICKSEENEWTICKETACTORS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSeeNewTicketActors));
        CLICKSEENEWTICKETACTORS.click();
    }
    public void ClickOnTheSeeServiceLevelOfNewTicket () {
        WebElement SERVICELEVELOFNEWTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickServiceLevelOfNewTicket));
        SERVICELEVELOFNEWTICKET.click();
    }
    public void ClickOnTheSeeLinkedTicketOfNewTicket () {
        WebElement LINKEDTICKETOFNEWTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickLinkedTicketOfNewTicket));
        LINKEDTICKETOFNEWTICKET.click();
    }
    public void ClickOnTheTimelinefilterOfNewTicket () {
        WebElement TIMELINEFILTEROFNEWTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickTimelineFilterforNewTicket));
        TIMELINEFILTEROFNEWTICKET.click();
    }
    public void SelectTheTimelinefilterOfNewTicket () {
        WebElement SELECTTIMELINEFILTEROFNEWTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectTimelinFilterForNewTicket));
        SELECTTIMELINEFILTEROFNEWTICKET.click();
    }
    public void ClickOnTheStatiSticsOfNewTicket () {
        WebElement CLICKSTATISTICSOFNEWTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickStatisticsOfNewTicket));
        CLICKSTATISTICSOFNEWTICKET.click();
    }
    public void ClickOnTheApprovalOfNewTicket () {
        WebElement CLICKAPPROVALOFNEWTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickApprovalofNewTicket));
        CLICKAPPROVALOFNEWTICKET.click();
    }
    public void ClickOnTheKnowledgeBaseOfNewTicket () {
        WebElement CLICKKNOWLEDGEBASEOFNEWTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickKnowledgeBaseofNewTicket));
        CLICKKNOWLEDGEBASEOFNEWTICKET.click();
    }
    public void ClickOnTheItemOfNewTicket () {
        WebElement CLICKITEMOFNEWTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickItemofNewTicket));
        CLICKITEMOFNEWTICKET.click();
    }
    public void ClickOnTheAllOfNewTicket () {
        WebElement CLICKIALLOFNEWTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAllofNewTicket));
        CLICKIALLOFNEWTICKET.click();
    }
    public void ClickOnTheSearchTheNewTicket () {
        WebElement CLICKSEARCHNEWTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SearchNewTicket));
        CLICKSEARCHNEWTICKET.click();
    }
    public void ClickOnTheSearchTheNewTicketStatus () {
        WebElement CLICKSEARCHNEWTICKETSTATUS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSearchNewTicketStatus));
        CLICKSEARCHNEWTICKETSTATUS.click();
    }
    public void SelectTheSearchTheNewTicketStatus () {
        WebElement SELECTSEARCHNEWTICKETSTATUS= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectSearchNewTicketStatus));
        SELECTSEARCHNEWTICKETSTATUS.click();
    }
    public void AgainClickOnTheSearchTheNewTicketStatus () {
        WebElement AGAINCLICKSEARCHNEWTICKETSTATUS= wait.until(ExpectedConditions.visibilityOfElementLocated(AgainSearchNewTicket));
        AGAINCLICKSEARCHNEWTICKETSTATUS.click();
    }
    public void ClickOnListOfTheNewTicket() {
        WebElement CLICKLISTOFNEWTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickListOfNewTicket));
        CLICKLISTOFNEWTICKET.click();
    }
    public void ClickOnTheCloseThePanelOfTheNewTicket() {
        WebElement CLICKCLOSEPANELOFNEWTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(CloseThePanelOfNewTicket));
        CLICKCLOSEPANELOFNEWTICKET.click();
    }
    public void ClickOnTheAddRuleOfTheNewTicket() {
        WebElement CLICKADDRULEOFNEWTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAddRuleOfNewTicket));
        CLICKADDRULEOFNEWTICKET.click();
    }
    public void ClickOnTheSelectRuleOfTheNewTicket() {
        WebElement CLICKSELECTRULEOFNEWTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSelectRuleOfNewTicket));
        CLICKSELECTRULEOFNEWTICKET.click();
    }
    public void SelectTheRuleOfTheNewTicket() {
        WebElement SELECTTHERULEOFNEWTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectRuleofNewTicket));
        SELECTTHERULEOFNEWTICKET.click();
    }
    public void DeleteTheRuleOfTheNewTicket() {
        WebElement DELETETHERULEOFNEWTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(DeleteRuleForNewTicket));
        DELETETHERULEOFNEWTICKET.click();
    }
    public void ClickOnTheAddGlobalRuleOfTheNewTicket() {
        WebElement ADDTHEGLOBALRULEOFNEWTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAddGlobalRuleOfNewTicket));
        ADDTHEGLOBALRULEOFNEWTICKET.click();
    }
    public void ClickOnTheSelectAddGlobalRuleOfTheNewTicket() {
        WebElement ADDTHESELECTGLOBALRULEOFNEWTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSelectGlobalRuleOfNewTicket));
        ADDTHESELECTGLOBALRULEOFNEWTICKET.click();
    }
    public void SelectTheAddGlobalRuleOfTheNewTicket() {
        WebElement SELECTTHEGLOBALRULEOFNEWTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectGlobalRuleOfNewTicket));
        SELECTTHEGLOBALRULEOFNEWTICKET.click();
    }
    public void DeleteTheGlobalRuleOfTheNewTicket() {
        WebElement DELETETHEGLOBALRULEOFNEWTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(DeleteTheGlobalRuleOfNewTicket));
        DELETETHEGLOBALRULEOFNEWTICKET.click();
    }
    public void AddGroupOfTheNewTicket() {
        WebElement ADDGROUPOFNEWTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(AddGroupOfNewTicket));
        ADDGROUPOFNEWTICKET.click();
    }
    public void ClickOnSelectGroupOfTheNewTicket() {
        WebElement CLICKSELECTGROUPOFNEWTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSelectGroupOfNewTicket));
        CLICKSELECTGROUPOFNEWTICKET.click();
    }
    public void SelectTheGroupOfTheNewTicket() {
        WebElement SELECTGROUPOFNEWTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectGroupOfNewTicket));
        SELECTGROUPOFNEWTICKET.click();
    }
    public void SaveTheCurrentSearchOfTheNewTicket() {
        WebElement SAVETHECURRENTSEARCHOFNEWTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SaveCurrentSearchOfNewTicket));
        SAVETHECURRENTSEARCHOFNEWTICKET.click();
    }
    public void EnterNameSaveTheCurrentSearchOfOfTheNewTicket(String EnterNameSaveCurrentSearchofnewticket) {
        WebElement ENTERNAMESAVECURRENTSERACHOFNEWTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterTheNameSaveCurrentSearchOfNewTicket));
        ENTERNAMESAVECURRENTSERACHOFNEWTICKET.sendKeys(EnterNameSaveCurrentSearchofnewticket);
    }
    public void AddTheCurrentSearchOfOfTheNewTicket() {
        WebElement ADDTHECURRENTSEARCHOFNEWTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(AddTheSaveCurrentSearchOfNewTicket));
        ADDTHECURRENTSEARCHOFNEWTICKET.click();
    }
    public void ClickOnBlankOfTheNewTicket() {
        WebElement CLICKONBLANKOFNEWTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickBlankOfNewTicket));
        CLICKONBLANKOFNEWTICKET.click();
    }
    public void ShowAsMapOfTheNewTicket() {
        WebElement SHOWASMAPOFNEWTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ShowAsMapOfNewTicket));
        SHOWASMAPOFNEWTICKET.click();
    }
    public void ShowTheTrasbinOfTheNewTicket() {
        WebElement SHOWTRASBINOFNEWTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ShowTheTrasbinOfNewTicket));
        SHOWTRASBINOFNEWTICKET.click();
    }
    public void ShowTheToggleSearchFilterOfTheNewTicket() {
        WebElement SHOWTOGGLESEARCHOFNEWTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ShowTheToggleSearchFilterOfNewTicket));
        SHOWTOGGLESEARCHOFNEWTICKET.click();
    }
    public void ClickOnChangeRownadPageOfNewTicket() {
        WebElement CHANGEROWANDPAGEOFNEWTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickRowAndPageOfNewTicket));
        CHANGEROWANDPAGEOFNEWTICKET.click();
    }
    public void SelectTheRownadPageOfNewTicket() {
        WebElement SELECTROWANDPAGEOFNEWTICKET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectRowandPageOfNewTicket));
        SELECTROWANDPAGEOFNEWTICKET.click();
    }





}
