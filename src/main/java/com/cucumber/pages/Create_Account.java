package com.cucumber.pages;

import com.cucumber.commonbase.Base;
import org.openqa.selenium.By;

public class Create_Account extends Base {

    private final By createAccountLink = By.xpath("//button[@class='btn btn-primary']");
    private final By firstName = By.xpath("//input[@name='firstName']");
    private final By lastName = By.xpath("//input[@name='lastName']");
    private final By email = By.xpath("//input[@name='email']");
    private final By password = By.xpath("//input[@name='password']");
    private final By confirmPassword = By.xpath("//input[@name='passwordReConfirm']");
    private final By signUpButton = By.xpath("//button[@class='btn btn-primary acc_btn_class']");

    public void clickOnCreateAccount() {
        driver.findElement(createAccountLink).click();
    }

    public void enterfirstName(String userFirstName) {
        driver.findElement(firstName).sendKeys(userFirstName);
    }

    public void enterlastName(String userLastName) {
        driver.findElement(lastName).sendKeys(userLastName);
    }

    public void enterEmail(String userEmail) {
        driver.findElement(email).sendKeys(userEmail);
    }

    public void enterPassword(String userPassword) {
        driver.findElement(password).sendKeys(userPassword);
    }

    public void enterConfirmPassword(String userConfirmPassword) {
        driver.findElement(confirmPassword).sendKeys(userConfirmPassword);
    }

    public void clickOnSignUp() {
        driver.findElement(signUpButton).click();
    }
}
