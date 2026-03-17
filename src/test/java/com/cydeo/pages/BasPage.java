package com.cydeo.pages;

import com.cydeo.utils.Driver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public abstract class BasPage {


    public  WebElement getElement(By by) {
       return Driver.getDriver().findElement(by);
    }
}
