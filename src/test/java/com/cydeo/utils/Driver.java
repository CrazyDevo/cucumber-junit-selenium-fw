package com.cydeo.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

import java.time.Duration;

public class Driver {


    private Driver() {
    }

    private static WebDriver driver;

    public static WebDriver getDriver() {



        if (driver==null){ //Singleton design pattern

            String browser = ConfigurationReader.get("browser");

            if (browser.equalsIgnoreCase("chrome")) {
                driver = new ChromeDriver();
            } else if (browser.equalsIgnoreCase("firefox")) {
                driver=new FirefoxDriver();
            } else if (browser.equalsIgnoreCase("ie")) {
                driver=new InternetExplorerDriver();
            }

            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        }


      return driver;
    }

    private static void closeDriver(){

        if (driver!=null){
            driver.quit(); //driver=null
            driver = null;

        }


    }



}
