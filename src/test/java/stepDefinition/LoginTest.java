package stepDefinition;

import config.BaseClass;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import pageObjects.LoginPage;

import java.time.Duration;
import java.util.List;

public class LoginTest {


LoginPage obj = new LoginPage();
    @When("user enters username")
    public void user_enters_username(){
    obj.enterUserName();
    }

    @And("user enters password")
    public void user_enters_password() {
     obj.enterPassword();
    }

    @And("user click on Login Button")
    public void user_click_on_login_button() {
     obj.clickLoginButton();
    }

    @Then("verify that user should be redirected to the profile page")
    public void verify_that_user_should_be_redirected_to_the_profile_page() {
    obj.verifyProfilePage();
    }


    @When("user enters valid or invalid {string} and {string}")
    public void userEntersValidOrInvalidAnd(String featuresusername, String featurespassword) throws InterruptedException {
        obj.enterValidOrInvalidUsername(featuresusername);
        obj.enterValidOrInvalidPassword(featurespassword);
        Thread.sleep(5000);
    }

    // Assertion page class e rakha good practice na. but rakha jay.

    @Then("verify that user receive an error {string}")
    public void verifyThatUserReceiveAnError(String expectedMessage) {
       // String actualMessage =  obj.errorMessage();
        //Assert.assertEquals(actualMessage, expectedMessage);
        SoftAssert soft = new SoftAssert();
        soft.assertEquals(obj.errorMessage(), expectedMessage);
        System.out.println("Error message assertion done");
    }



}
