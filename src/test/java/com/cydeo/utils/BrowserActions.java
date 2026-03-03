package com.cydeo.utils;

import org.openqa.selenium.WebElement;

import static com.cydeo.utils.WaitActions.waitForClickability;
import static com.cydeo.utils.WaitActions.waitForVisibility;

public class BrowserActions {


    public static void click(WebElement element) {
        waitForClickability(element, Integer.parseInt(ConfigurationReader.get("timeout")));
        element.click();
    }

    public static void type(WebElement element, String text) {
        waitForVisibility(element, Integer.parseInt(ConfigurationReader.get("timeout")));
        element.sendKeys(text);
    }


}
