package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class superadmin {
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
    private By SelectDefaultProfile =By.xpath("(//li[@role='option'])[3]");



    // Constructor to initialize driver
    public superadmin(WebDriver driver) {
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










}
