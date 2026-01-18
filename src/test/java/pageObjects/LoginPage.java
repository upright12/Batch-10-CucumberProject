package pageObjects;

import config.BaseClass;
import org.jsoup.Connection;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import utility.CommonUtility;

import java.time.Duration;

public class LoginPage {


    By userNamePath = By.xpath("//input[@name='username-44']");
    By passwordPath = By.xpath("//input[@name='user_password-44']");
    By loginButtonPath = By.id("um-submit-btn");
    By namePath = By.xpath("//span[contains(text(),'Upright Tech')]");
    By yourAccountPath = By.xpath("//a[contains(text(), 'Your account')]");
    By errorMessagePath = By.xpath("//div[@id='um-error-for-user_password-44']");

    public void enterUserName() {
// List<WebElement> userName = driver.findElements(userNamePath);
        BaseClass.getDriver().findElement(userNamePath).sendKeys("TestUser");

    }

    public void enterPassword() {
        BaseClass.getDriver().findElement(passwordPath).sendKeys("Test@123");

    }

    public void clickLoginButton() {
        CommonUtility.elementToBeClickable(loginButtonPath, 5);
        BaseClass.getDriver().findElement(loginButtonPath).click();

    }

    public void verifyProfilePage(){
    String myNameText = BaseClass.getDriver().findElement(namePath).getText();
        System.out.println(myNameText);
        Assert.assertEquals(myNameText,"Upright Tech");
      String myAccountText =  BaseClass.getDriver().findElement(yourAccountPath).getText();
      Assert.assertEquals(myAccountText, "Your Account");
    }

    public void enterValidOrInvalidUsername(String username){
        BaseClass.getDriver().findElement(userNamePath).sendKeys(username);
    }

    public void enterValidOrInvalidPassword(String password){
        BaseClass.getDriver().findElement(passwordPath).sendKeys(password);
    }


    public String errorMessage(){
        String actualErrorText = BaseClass.getDriver().findElement(errorMessagePath).getText();
        System.out.println(actualErrorText);
   return actualErrorText;
       // return BaseClass.getDriver().findElement(errorMessagePath).getText();
    }

}