package stepDefinition;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.PracticePage;

public class PracticeTest {
    PracticePage obj = new PracticePage();
    @When("user click on open Window button")
    public void user_click_on_open_window_button() {
obj.clickOpenWindow();
    }


    @Then("verify a text in the new windows")
    public void verify_a_text_in_the_new_windows() {
obj.verifyTextInNewWindow();
    }


    @Then("verify that user returns to first window")
    public void verify_that_user_returns_to_first_window() {
obj.returnFirstWindow();
    }


    @When("user click on Accounts")
    public void user_click_on_accounts() throws InterruptedException {
    obj.clickOnAccounts();
    }

    @When("user login using valid credential")
    public void user_login_using_valid_credential() {

    }

    @Then("a text of login successful and account number should be displayed")
    public void a_text_of_login_successful_and_account_number_should_be_displayed() {

    }


}
