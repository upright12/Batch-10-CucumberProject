package stepDefinition;

import config.BaseClass;
import io.cucumber.java.en.Given;
import pageObjects.MainMenu;

public class BackgroundSteps {
MainMenu obj = new MainMenu();
    @Given("user should be in the registration page")
    public void user_should_be_in_the_registration_page() throws InterruptedException {
    obj.navigateToRegistration();

    }

    @Given("user is in the login page")
    public void user_is_in_the_login_page() throws InterruptedException {
    obj.clickOnImageforLogin();
    }

    @Given("user is in the practice page")
    public void user_is_in_the_practice_page() throws InterruptedException {
        obj.clickOnPractice();
    }

}
