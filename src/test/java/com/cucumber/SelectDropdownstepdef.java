package com.cucumber;

import com.cucumber.pages.Loginn;
import com.cucumber.pages.SelectDropDown;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SelectDropdownstepdef {

    SelectDropDown selectDropDown = new SelectDropDown();
    Loginn login = new Loginn();

    @When("User selects dropdown option from {string} option")
    public void userSelectsDropdownOptionFromOption(String option) {
        login.openwebsite();
        selectDropDown.selectOptionfromdropdown(option);
    }

    @Then("Select second option from dropdown")
    public void selectSecondOptionFromDropdown() {
        System.out.println("User selects second option from dropdown");
    }
}
