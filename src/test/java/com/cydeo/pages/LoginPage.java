package com.cydeo.pages;
import static com.cydeo.utils.ElementHelper.getElement;

public class LoginPage {


    public void enterUsername(String username) {
        getElement(getClass().getSimpleName(), "usernameInput").sendKeys(username);
    }

    public void enterPassword(String password) {
        getElement(getClass().getSimpleName(), "passwordInput").sendKeys(password);
    }

    public void clickLoginButton() {
        getElement(getClass().getSimpleName(), "loginButton").click();
    }

    public String getTitleOfThePage(){
      return   getElement(getClass().getSimpleName(), "loginPageTitle").getText();
    }


}
