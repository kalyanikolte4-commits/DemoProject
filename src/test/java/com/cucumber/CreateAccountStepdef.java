package com.cucumber;

import com.cucumber.pages.Create_Account;
import com.cucumber.pages.Loginn;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CreateAccountStepdef {

    Create_Account createAccount = new Create_Account();
    Loginn login = new Loginn();

    @When("user clicks on create new account link")
    public void userClicksOnCreateNewAccountLink() {
        login.openwebsite();
createAccount.clickOnCreateAccount();
        createAccount.enterfirstName("kalyani");
        createAccount.enterlastName("Kolte");
        createAccount.enterEmail("kalyanikolte4@gmail.com");
        createAccount.enterPassword("Admin@123");
        createAccount.enterConfirmPassword("Admin@123");
        createAccount.clickOnSignUp();
    }

    @Then("user should be navigated to create account page")
    public void userShouldBeNavigatedToCreateAccountPage() {
        System.out.println("Account created successfully");
    }
}
