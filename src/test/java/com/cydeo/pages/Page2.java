package com.cydeo.pages;

import com.cydeo.utils.Driver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Page2 extends BasPage {

  private   By loginButton = By.id("login");
  private   By username = By.id("username");
  private   By password = By.id("password");



  public void clickLoginButton() {
     getElement(this.loginButton).click();
  }

  public void typeUsername(String username) {
      getElement(this.username).sendKeys(username);
  }

  public void typePassword(String password) {
      getElement(this.password).sendKeys(password);
  }


    @Override
    public WebElement getElement(By locator) {
    return super.getElement(locator);
    }
}
