package com.cucumber;

import com.cucumber.pages.Loginn;
import com.cucumber.pages.ScrollDown;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ScrollDownStepdef {

    Loginn log = new Loginn();
    ScrollDown scroll = new ScrollDown();

    @Given("URL is launched")
    public void urlIsLaunched() {
        log.openwebsite();
    }

    @When("user click on Rush delivery")
    public void userClickOnRushDelivery() {
        scroll.ClickonRushDelivery();
    }

    @Then("User should see products list on kapruka after scrolling into page")
    public void userShouldSeeProductsListOnKaprukaAfterScrollingIntoPage() {
        scroll.kaprukaProducts();
        List<WebElement> products = scroll.gettabledta();
        if (products.size() > 0) {
            System.out.println("Products are displayed: " + products.size());
        } else {
            throw new AssertionError("No products found!");
        }
    }
}
