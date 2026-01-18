package pageObjects;

import config.BaseClass;
import org.openqa.selenium.By;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class MainMenu {

Actions action = new Actions(BaseClass.getDriver());

//<a
// class="mega-menu-link"
// href="https://uprightforum.tech/"
// aria-current="page"
// tabindex="0">
// Home
// </a>

    //By home = By.linkText("Home");
    By home = By.xpath("//a[text() = 'Home']");

    By practice = By.linkText("Practice");

    By login = By.xpath("//i[@class = 'fas fa-user']");

    By registration = By.linkText("Registration");

    By classNote = By.xpath("//a[text() = 'Class Notes']");


    public void clickOnPractice() {
        BaseClass.getDriver().findElement(practice).click();
    }


    public void clickOnImageforLogin() {
        BaseClass.getDriver().findElement(login).click();
    }


    public void navigateToRegistration() {
        clickOnImageforLogin();
        BaseClass.getDriver().findElement(registration).click();
    }

// mouse hover over, rightClick, double click, drag and drop, keyboard Action, down arrow, up arrow
// copy paste,  --- Actions Class..
    public void hoverOverOnClassNote() {
        WebElement classNoteElement = BaseClass.getDriver().findElement(classNote);
        action.moveToElement(classNoteElement).build().perform();

    }


}