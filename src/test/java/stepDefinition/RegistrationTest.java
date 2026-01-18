package stepDefinition;

import config.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import pageObjects.RegistrationPage;
import utility.CommonUtility;

import java.io.IOException;
import java.util.List;


public class RegistrationTest {
    RegistrationPage obj = new RegistrationPage(BaseClass.getDriver());



    @When("user enters the username")
    public void user_enters_the_username() {
    obj.enterUserName();
    }

    @When("user enters first name")
    public void user_enters_first_name() throws IOException {

       obj.enterFirstName();
        CommonUtility.screenShot();
    }

    @When("user enters last name")
    public void user_enters_last_name() {

    }

    @When("user enters email")
    public void user_enters_email() {

    }

    @When("user enters the password")
    public void user_enters_the_password() {

    }

    @When("user confirms password")
    public void user_confirms_password() {

    }


    @When("user select types")
    public void user_select_types() {
    Select sel = new Select(BaseClass.getDriver().findElement(By.xpath("")));
    List<WebElement> allOptions = sel.getOptions();
    allOptions.size();
  String lastOption =  allOptions.get(9).getText();
  sel.selectByVisibleText(lastOption);
    }



    @When("user select Country")
    public void user_select_country() {

    }

    @When("user click on register button")
    public void user_click_on_register_button() {

    }

    @Then("verify that user receives a confirmation message")
    public void verify_that_user_receives_a_confirmation_message() {

    }



}
