package com.cydeo;


import com.cydeo.pages.LoginPage;
import com.cydeo.utils.Driver;

public class Test {

    public static void main(String[] args) {
        Driver.getDriver().get("https://the-internet-5chk.onrender.com/login");
        LoginPage loginPage = new LoginPage();
        loginPage.enterUsername("tomsmith");
        loginPage.enterPassword("SuperSecretPassword");
        loginPage.clickLoginButton();
        Driver.closeDriver();
    }
}
