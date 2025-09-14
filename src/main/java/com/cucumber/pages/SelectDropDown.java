package com.cucumber.pages;

import com.cucumber.commonbase.Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class SelectDropDown extends Base {

    WebElement dropdown = driver.findElement(By.xpath("//select[@class='lang_selectbox mdb-select md-form']"));
    public void selectOptionfromdropdown(String option)
    {
        dropdown.click();

    }


}
