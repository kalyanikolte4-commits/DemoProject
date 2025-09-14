package com.cucumber.pages;

import com.cucumber.commonbase.Base;
import org.openqa.selenium.By;

public class Loginn extends Base {
    private final By Email = By.xpath("//input[@id='exampleInputEmail1']");
    private final By Password = By.xpath("//input[@id='exampleInputPassword1']");
    private final By Login = By.xpath("//input[@name='Login']");

    public void openwebsite() {
        driver.manage().window().maximize();
        driver.get("https://www.kapruka.com/shops/customerAccounts/accountLogin.jsp");
    }

    public void enterEmail(String username) {
        driver.findElement(Email).sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.findElement(Password).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(Login).click();
    }
}
