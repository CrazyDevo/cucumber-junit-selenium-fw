package com.cydeo.step_definitions;

import com.cydeo.utils.Driver;
import io.cucumber.java.en.*;

public class ExamplePageStepDefs {

    @Given("Given step")
    public void given_step() {
        Driver.getDriver().get("https://www.google.com");
    }
    @When("When step")
    public void when_step() {

    }

    @Given("As a user I want to pass my password {string}")
    public void as_a_user_i_want_to_pass_my_password(String password) {

        if (password.isEmpty() || password.isBlank()){
            password=System.getProperty("userPassword");
        }

        System.out.println(password);


    }
}
