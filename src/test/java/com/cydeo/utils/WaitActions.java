package com.cydeo.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitActions {


    private WaitActions() {
    }

    private static WebDriverWait getWait(int seconds) {
        return new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(seconds));
    }


    public static void waitForVisibility(WebElement element, int seconds) {
        getWait(seconds).until(ExpectedConditions.visibilityOf(element));
    }


    public static void waitForClickability(WebElement element, int seconds) {
        getWait(seconds).until(ExpectedConditions.elementToBeClickable(element));
    }

    /**
     *
     * @param locator
     * @param seconds
     */
    public static void waitForPresence(By locator, int seconds){
        getWait(seconds).until(ExpectedConditions.presenceOfElementLocated(locator));
    }

}
