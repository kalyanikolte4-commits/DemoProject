package com.cucumber.pages;

import com.cucumber.commonbase.Base;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ScrollDown extends Base {

    WebElement rushDel = driver.findElement(By.xpath("//span[normalize-space()='Rush delivery']"));
    WebElement Product = driver.findElement(By.xpath("//h2[normalize-space()='Top Same Day Delivery Products on Kapruka']"));

    public void ClickonRushDelivery() {
        rushDel.click();
    }

    public void kaprukaProducts() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true)", Product);
    }

    public List<WebElement> gettabledta() {
        return driver.findElements(By.xpath("//h2[text()='Top Same Day Delivery Products on Kapruka']//following::table"));
    }
}
