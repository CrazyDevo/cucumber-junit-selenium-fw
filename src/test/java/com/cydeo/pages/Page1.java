package com.cydeo.pages;

import com.cydeo.utils.Driver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Page1 {

    /*
    PageFactory with @FindBy annotation
     */

    public Page1() {

        PageFactory.initElements(Driver.getDriver(),this);
    }


    @FindBy(id = "id_of_element")
    private WebElement loginButton;


    @FindBy(xpath = "(//input)[1]")
    private WebElement username;

    public void clickLoginButton() {
        loginButton.click();
    }

    public void enterUsername(String username) {
        this.username.sendKeys(username);
    }





}
