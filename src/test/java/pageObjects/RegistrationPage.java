package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import utility.CommonUtility;

import java.util.List;



public class RegistrationPage {
    WebDriver driver;
    public RegistrationPage(WebDriver driver){
        this.driver = driver;
    }


  //  List<WebElement> inputElements= driver.findElements(By.xpath("//input[@class='form-control']"));

    By userNamePath = By.xpath("//input[@name ='your-username']");
    By firstNamePath = By.xpath("//input[@name='your-first-name']");
    By classPath = By.xpath("//input[@class ='form-control']");

    public void enterUserName(){

        CommonUtility.elementToBeVisible(userNamePath,10);
         driver.findElement(userNamePath).sendKeys("bashir_12");
     }

      public void enterFirstName(){
//List<WebElement> firstName = driver.findElements(classPath);
          driver.findElement(firstNamePath).sendKeys("Bashir");
        // driver.findElement(firstNamePath).sendKeys("Bashir");
      }

//        public void verifyFirstNameField(){
//         Assert.assertTrue(inputElements.get(1).isDisplayed(), "not true");
//
//        }

    /**
     * created by Fahid on date---
     */
    public void enterLastName(){

    }

}
