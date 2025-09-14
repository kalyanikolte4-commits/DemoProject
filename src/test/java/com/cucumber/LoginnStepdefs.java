package com.cucumber;

import com.cucumber.commonbase.Base;
import com.cucumber.pages.Loginn;
import io.cucumber.java.en.*;

public class LoginnStepdefs extends Base {

    Loginn loginn;

    public LoginnStepdefs() {
        loginn = new Loginn();
    }

    @Given("Kapruka is launched")
    public void kapruka_is_launched() {
        loginn.openwebsite();
    }

    @When("user enters email and password")
    public void user_enters_email_and_password() {
        loginn.enterEmail("kalyanikolte5@gmail.com");
        loginn.enterPassword("Admin@123");
    }

    @Then("login should be successfully")
    public void login_should_be_successfully() {
        loginn.clickLogin();
    }
}
