package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {



    private WebDriver driver;
    private WebDriverWait wait;

    // Define locators
    private By usernameField = By.xpath("(//input[@class='form-control'])[1]");
    private By passwordField = By.xpath("(//input[@class='form-control'])[2]");
    private By Login = By.xpath("//button[@class='btn btn-primary w-100']");
private By Remeberme =By.xpath("//span[text()='Remember me']");
    private By Helpdesk =By.xpath("( (//div[@class='container-tight py-6'])[1]//a)[2]");
private By ClickHH =By.xpath("(//a[contains(@class,'nav-link d-flex lh-1 text-reset p-1 dropdown-toggle user-menu-dropdown-toggle')])[2]");
private By ClickLogout =By.xpath("(//a[@title='Logout'])[2]");
private By Profile =By.xpath("(//div[contains(@class,'dropdown dropstart')])[3]");
private By ChangeProfile =By.xpath("(//a[contains(@class,'dropdown-item')][normalize-space()='Self-Service'])[2]");
private By ClickCompanyname =By.xpath("(//a[@title='Leader Group (tree structure)'][normalize-space()='Leader Group (tree structure)'])[2]");
private By SelectEntity =By.xpath("(//span[@class='fancytree-node'])[1]");
    private By SearchEntity =By.xpath("//div[@class='dropdown-menu p-3 show']//input");
private By ClearEntity =By.xpath("(//a[@class='btn btn-icon btn-outline-secondary'])[2]");
private By SelectAllEntity =By.xpath("(//a[@class='btn btn-secondary'])[2]");
private By ClickLanguage =By.xpath("(//form[@name='switchlang'])[2]");
private By SelectLanguage =By.xpath("(//li[@role='option'])[1]");
private By SearchLanguage =By.xpath("(//input[@role='searchbox'])[1]");
private By ClickMySettings =By.xpath("(//a[@title='My settings'][normalize-space()='My settings'])[2]");
private By ClickSurname =By.xpath("(//input[@class='form-control'])[4]");
private By EnterSurname =By.xpath("(//input[@class='form-control'])[4]");
private By ClickSave =By.xpath("(//input[@name='update'])[1]");
private By ClickUpdateLanguae =By.xpath("(//span[@class='select2-selection__arrow'])[3]");
private By SelectUpdateLanguage =By.xpath("(//li[@role='option'])[1]");
private By UpdatePassword =By.xpath("(//input[@id='password'])[1]");
private By ConfirmPassword =By.xpath("(//input[@id='password2'])[1]");
private By PhoneNumber =By.xpath("//input[@name='mobile']");
private By EmployeeID =By.xpath("//input[@name='registration_number']");
private By UpdateTimeZone =By.xpath("(//span[@role='presentation'])[4]");
private By SelectTimeZone =By.xpath("(//li[@role='option'])[1]");

private By ClickUpdateEmail =By.xpath("(//input[@name='_useremails[6]'])[1]");
private By EnterUpdateEmail =By.xpath("(//input[@name='_useremails[6]'])[1]");
private By ClickDefaultprofile =By.xpath("(//span[@role='combobox'])[5]");
private By SelectDefaultProfile =By.xpath("(//li[@role='option'])[3]");



private By SelectLocation =By.xpath("(//span[@role='presentation'])[7]");
private By ClickSelectLocation =By.xpath("(//li[@role='option'])[3]");
private By ClickPersonlization =By.xpath("//a[text()='Personalization']");
private By DisplayFirstnameandLastname= By.xpath("(//span[@role='presentation'])[11]");
private By SelectDisplayFirstnameandLastname= By.xpath("(//li[@role='option'])[1]");
private By DisplayDateFormat =By.xpath("(//span[@role='presentation'])[10]");
private By SelectDateFormat= By.xpath("(//li[@role='option'])[1]");
private By DisplayNumberFormat =By.cssSelector("#tabsbody > table > tbody > tr:nth-child(3) > td:nth-child(4) > span > span.selection > span");
private By SelectNumberFormat =By.xpath("(//li[@role='option'])[1]");
private By ClickResultDisplay =By.cssSelector("#tabsbody > table > tbody > tr:nth-child(4) > td:nth-child(2) > span > span.selection > span");
private By SelectResultFormat =By.xpath("(//li[@role='option'])[1]");
private By ClickDisplayCounter =By.cssSelector("#tabsbody > table > tbody > tr:nth-child(6) > td:nth-child(2) > span > span.selection > span");
private By SelectCounter =By.xpath("(//li[@role='option'])[1]");
private By ClickChangeNotificationFormat =By.cssSelector("#tabsbody > table > tbody > tr:nth-child(8) > td:nth-child(2) > span > span.selection > span") ;
private By SelectNotificationFormat =By.xpath("(//li[@role='option'])[1]");
private By ClickPDFExport =By.cssSelector("#tabsbody > table > tbody > tr:nth-child(9) > td:nth-child(2) > span > span.selection > span");
private By SelectPDFExport =By.xpath("(//li[@role='option'])[1]");
private By ClickPalatte =By.cssSelector("#tabsbody > table > tbody > tr:nth-child(10) > td:nth-child(2) > span > span.selection > span");
private By SelectPalatte =By.xpath("(//li[@role='option'])[1]");
private By ClickChangePageLayout =By.cssSelector("#tabsbody > table > tbody > tr:nth-child(11) > td:nth-child(2) > span > span.selection > span");
private By SelectPageLayout =By.xpath("(//li[@role='option'])[2]");
private By ClickCreatedItemAfterCreation =By.cssSelector("#tabsbody > table > tbody > tr:nth-child(4) > td:nth-child(4) > span > span.selection > span");
private By SelectCreatedItemAfterCreation =By.xpath("(//li[@role='option'])[1]");
private By ClickChangeTimelineDateDisplayFormat =By.cssSelector("#tabsbody > table > tbody > tr:nth-child(20) > td:nth-child(2) > span > span.selection > span");
private By SelectChangeTimelineDateDisplayFormat =By.xpath("(//li[@role='option'])[2]");

private By ClickDefaultAssets =By.cssSelector("#tabsbody > table > tbody > tr:nth-child(27) > td:nth-child(4) > span > span.selection > span");
private By SelectDefaultAssets =By.xpath("(//li[@role='option'])[2]");






    // Constructor to initialize driver
    public LoginPage(WebDriver driver) {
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
    public void clickontheremeberme() {
        WebElement REMEMBERME = wait.until(ExpectedConditions.visibilityOfElementLocated(Remeberme));
        REMEMBERME.click();
    }

    public void clickontheHelpdesk() {
        WebElement HELPDESK = wait.until(ExpectedConditions.visibilityOfElementLocated(Helpdesk));
        HELPDESK.click();
    }
    public void clickontheHH() {
        WebElement CLICKHH = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickHH));
        CLICKHH.click();
    }
    public void clickontheLogout() {
        WebElement LOGOUT = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickLogout));
        LOGOUT.click();
    }
    public void clickontheProfile() {
        WebElement PROFILE = wait.until(ExpectedConditions.visibilityOfElementLocated(Profile));
        PROFILE.click();
    }
    public void clickChangeontheProfile() {
        WebElement CHANGEPROFILE = wait.until(ExpectedConditions.visibilityOfElementLocated(ChangeProfile));
        CHANGEPROFILE.click();
    }
    public void clickOnTheCompanyName() {
        WebElement CLICKCOMPANYNAME = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickCompanyname));
        CLICKCOMPANYNAME.click();
    }
    public void SelectTheEntity() {
        WebElement ENTITY = wait.until(ExpectedConditions.visibilityOfElementLocated(SelectEntity));
        ENTITY.click();
    }
    public void SearchTheEntity(String SearchOnEntity) {
        WebElement SEARCH = wait.until(ExpectedConditions.visibilityOfElementLocated(SearchEntity));
        SEARCH.sendKeys(SearchOnEntity);
    }

    public void ClearTheEntity() {
        WebElement CLEAR = wait.until(ExpectedConditions.visibilityOfElementLocated(ClearEntity));
        CLEAR.click();
    }
    public void SelectAllTheEntity() {
        WebElement SELECTALL = wait.until(ExpectedConditions.visibilityOfElementLocated(SelectAllEntity));
        SELECTALL.click();
    }

    public void ClickOnTheChangeLanguage() {
        WebElement LANGUAGE = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickLanguage));
        LANGUAGE.click();
    }
    public void SelectTheLanguage() {
        WebElement SELECTLANGUAGE = wait.until(ExpectedConditions.visibilityOfElementLocated(SelectLanguage));
        SELECTLANGUAGE.click();
    }

    public void SearchTheLanguage(String SLanguage)
    {
        WebElement SEARCHLANGUAGE = wait.until(ExpectedConditions.visibilityOfElementLocated(SearchLanguage));
        SEARCHLANGUAGE.sendKeys(SLanguage);
    }
    public void ClickOnMySetting() {
        WebElement MYSETTINGS = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickMySettings));
        MYSETTINGS.click();
    }
    public void ClickOnTheSurname() {
        WebElement SURNAME = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSurname));
        SURNAME.clear();
    }
    public void EnterTheSurname(String ESurname) {
        WebElement ENTERSURNAME = wait.until(ExpectedConditions.visibilityOfElementLocated(EnterSurname));
        ENTERSURNAME.sendKeys(ESurname);
    }
    public void ClickOnTheSave() {
        WebElement SAVE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSave));
        SAVE.click();
    }
    public void ClickOnTheUpdateLanguage() {
        WebElement UPDATELANGUAGE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickUpdateLanguae));
        UPDATELANGUAGE.click();
    }
    public void SelectTheUpdateLanguage() {
        WebElement SELECTUPDATELANGUAGE= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectUpdateLanguage));
        SELECTUPDATELANGUAGE.click();
    }
    public void ClickOnTheUpdatePassword(String UPassword) {
        WebElement UPDATEPASSWORD= wait.until(ExpectedConditions.visibilityOfElementLocated(UpdatePassword));
        UPDATEPASSWORD.sendKeys(UPassword);
    }
    public void ClickOnTheConfirmPassword(String CPassword) {
        WebElement CONFIRMPASSWORD= wait.until(ExpectedConditions.visibilityOfElementLocated(ConfirmPassword));
        CONFIRMPASSWORD.sendKeys(CPassword);
    }
    public void UpdateThePhoneNumber(String UPhone) {
        WebElement PHONENUMBER= wait.until(ExpectedConditions.visibilityOfElementLocated(PhoneNumber));
        PHONENUMBER.sendKeys(UPhone);
    }
    public void UpdateTheEmployeeID(String UID) {
        WebElement EMPLOYEEID= wait.until(ExpectedConditions.visibilityOfElementLocated(EmployeeID));
        EMPLOYEEID.sendKeys(UID);
    }
    public void ClickOnTheUpdateTimeZone() {
        WebElement TIMEZONE= wait.until(ExpectedConditions.visibilityOfElementLocated(UpdateTimeZone));
        TIMEZONE.click();
    }
    public void SelectTheTimeZone() {
        WebElement SELECTTIMEZONE= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectTimeZone));
        SELECTTIMEZONE.click();
    }

    public void CClickOnTheUpdateEmail() {
        WebElement CLICKUPDATEEMAIL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickUpdateEmail));
        CLICKUPDATEEMAIL.clear();
    }
    public void EnterTheUpdateEmail(String EUpdateEmail) {
        WebElement ENTERUPDATEEMAIL= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterUpdateEmail));
        ENTERUPDATEEMAIL.sendKeys(EUpdateEmail);
    }

    public void ClickOnDeafaultProfile() {
        WebElement CLICKDEFAULTPROFILE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDefaultprofile));
        CLICKDEFAULTPROFILE.click();
    }
    public void SelectTheDeafaultProfile() {
        WebElement SELECTDEFAULTPROFILE= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectDefaultProfile));
        SELECTDEFAULTPROFILE.click();
    }

    public void ClickOnTheSelectLocation() {
        WebElement SELECTLOCATION= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectLocation));
        SELECTLOCATION.click();
    }
    public void UpdateTheSelectLocation() {
        WebElement UPDATESELECTLOCATION= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSelectLocation));
        UPDATESELECTLOCATION.click();
    }
    public void ClickOnThePersonlization() {
        WebElement CLICKPERSONLIZATION= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickPersonlization));
        CLICKPERSONLIZATION.click();
    }
    public void ClickOnTheDisplayFirstnameandLastname() {
        WebElement FIRSTNAMEANDLASTNAME= wait.until(ExpectedConditions.visibilityOfElementLocated(DisplayFirstnameandLastname));
        FIRSTNAMEANDLASTNAME.click();
    }
    public void SelectTheDisplayFirstnameandLastname() {
        WebElement SELECTFIRSTNAMEANDLASTNAME= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectDisplayFirstnameandLastname));
        SELECTFIRSTNAMEANDLASTNAME.click();
    }
    public void ClickOnTheDisplayDateFormat() {
        WebElement DATEFORMAT= wait.until(ExpectedConditions.visibilityOfElementLocated(DisplayDateFormat));
        DATEFORMAT.click();
    }
    public void SelectTheDateFormat() {
        WebElement SELECTDATEFORMAT= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectDateFormat));
        SELECTDATEFORMAT.click();
    }
    public void ClickTheDisplayNumberFormat() {
        WebElement NUMBERFORMAT= wait.until(ExpectedConditions.visibilityOfElementLocated(DisplayNumberFormat));
        NUMBERFORMAT.click();
    }
    public void SelectTheNumerFormat() {
        WebElement SELECTNUMBERFORMAT= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectNumberFormat));
        SELECTNUMBERFORMAT.click();
    }
    public void ClickOnTheResultDisplayFormat() {
        WebElement RESULTDISPLAY= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickResultDisplay));
        RESULTDISPLAY.click();
    }
    public void SelectTheResultFormat() {
        WebElement SELECTRESULTFORMAT= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectResultFormat));
        SELECTRESULTFORMAT.click();
    }
    public void ClickOnTheDisplayCounter() {
        WebElement CLICKCOUNTER= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDisplayCounter));
        CLICKCOUNTER.click();
    }
    public void SelectTheCounter() {
        WebElement SELECTCOUNTER= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectCounter));
        SELECTCOUNTER.click();
    }
    public void ClickOnTheChangeNotificationFormat() {
        WebElement CLICkNOTIFICATIONSFORMAT= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickChangeNotificationFormat));
        CLICkNOTIFICATIONSFORMAT.click();
    }
    public void SelectTheNotificationFormat() {
        WebElement SELECTNOTIFICATION= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectNotificationFormat));
        SELECTNOTIFICATION.click();
    }
    public void ClickOnThePDFExportFormat() {
        WebElement CLICkPDFFORMAT= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickPDFExport));
        CLICkPDFFORMAT.click();
    }
    public void SelectThePDFExportFormat() {
        WebElement SELECTPDFEXPORT= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectPDFExport));
        SELECTPDFEXPORT.click();
    }
    public void ClickOnThePalatteFormat() {
        WebElement CLICkPALATTEFORMAT= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickPalatte));
        CLICkPALATTEFORMAT.click();
    }
    public void SelectThePalatteFormat() {
        WebElement SELECTPALATTEFORMAT= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectPalatte));
        SELECTPALATTEFORMAT.click();
    }
    public void ClickOnThePageLayoutFormat() {
        WebElement CLICkPAGELAYOUT= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickChangePageLayout));
        CLICkPAGELAYOUT.click();
    }
    public void SelectThePageLayoutFormat() {
        WebElement SELECTPAGELAYOUTFORMAT= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectPageLayout));
        SELECTPAGELAYOUTFORMAT.click();
    }

    public void ClickOnTheCreatedItemAfterCreation() {
        WebElement CLICKCREATEDITEMAFTERCREATION= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickCreatedItemAfterCreation));
        CLICKCREATEDITEMAFTERCREATION.click();
    }
    public void SelectTheCreatedItemAfterCreation() {
        WebElement SELECTCREATEDITEMAFTERCREATION= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectCreatedItemAfterCreation));
        SELECTCREATEDITEMAFTERCREATION.click();
    }
public void ClickonTheChangeTimelineDateDisplayFormat()
{
    WebElement CLICKTIMELINEDATEDISPLAY= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickChangeTimelineDateDisplayFormat));
    CLICKTIMELINEDATEDISPLAY.click();
}
public void SelectTheChangeTimelineDateDisplayFormat()
    {
        WebElement SELECTTIMELINEDATEDISPLAY= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectChangeTimelineDateDisplayFormat));
        SELECTTIMELINEDATEDISPLAY.click();
    }
public void ClickonTheDeafultAsset()
{
    WebElement CLICKDEFAULTASSET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDefaultAssets));
    CLICKDEFAULTASSET.click();
}
public void SelectTheDeafultAsset()
    {
        WebElement SELECTDEFAULTASSET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectDefaultAssets));
        SELECTDEFAULTASSET.click();
    }













}
