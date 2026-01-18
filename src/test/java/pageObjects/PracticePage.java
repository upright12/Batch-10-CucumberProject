package pageObjects;

import config.BaseClass;
import org.jsoup.Connection;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.util.Set;

public class PracticePage {

    String firstWindowId;
    By OpenWindowPath = By.xpath("//button[contains(text(), 'open window')]");
    By homeSearchPath = By.xpath("//input[@name = 's']");
    By clickExpanderPath = By.xpath("//div[@id = 'expander']");
    public void clickOpenWindow(){
        firstWindowId =    BaseClass.getDriver().getWindowHandle();
        System.out.println("First Window Id = "+  firstWindowId);
        BaseClass.getDriver().findElement(OpenWindowPath).click();

    }

    public void verifyTextInNewWindow(){
        // switch to new Window
      Set<String> multipleWindowID =  BaseClass.getDriver().getWindowHandles();

      for (String m: multipleWindowID){
      if(!m.equals(firstWindowId))  {
       BaseClass.getDriver().switchTo().window(m);
          }
      }
      BaseClass.getDriver().findElement(homeSearchPath).sendKeys("Java");

     // Actions action = new Actions(BaseClass.getDriver());
      BaseClass.getDriver().findElement(homeSearchPath).sendKeys(Keys.ENTER);
    }


    public void returnFirstWindow(){
        BaseClass.getDriver().switchTo().window(firstWindowId);
        BaseClass.getDriver().findElement(clickExpanderPath).click();

    }
//----------------------------- Frame -----------------------------------------------
        By accountPath = By.linkText("Account");
        By framePath = By.xpath("//iframe[@src = 'https://uprightautomation.online/']");
    public void clickOnAccounts() throws InterruptedException {
       // BaseClass.getDriver().switchTo().frame(0);
        BaseClass.getDriver().switchTo().frame(BaseClass.getDriver().findElement(framePath));
      WebElement accountElement =  BaseClass.getDriver().findElement(accountPath);
      Thread.sleep(10000);
      Actions obj = new Actions(BaseClass.getDriver());
      obj.moveToElement(accountElement).build().perform();

    }



}
