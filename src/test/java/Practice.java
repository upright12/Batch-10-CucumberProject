import config.BaseClass;
import org.jsoup.Connection;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Set;

public class Practice {
    // how to handle dropdown in UI?

    public void dropDown(){
        // dropdown xpath
     WebElement dd = BaseClass.getDriver().findElement(By.xpath("//select[@id='fas;fjlas']"));

    Select obj = new Select(dd);
    obj.selectByIndex(5);
    obj.selectByValue(" ");

    }

 public void alert(){
       // Alert obj = BaseClass.getDriver().switchTo().alert();
     BaseClass.getDriver().switchTo().alert().getText();
   // String myText = obj.getText();
 }

 public void actions(){
        // hover over,
WebElement classNotePath = BaseClass.getDriver().findElement(By.xpath(" "));
     Actions obj = new Actions(BaseClass.getDriver());
     obj.moveToElement(classNotePath).build().perform();

     obj.contextClick(classNotePath).build().perform(); // right Click
     obj.doubleClick(classNotePath).build().perform();

    // obj.dragAndDrop("", "").build().perform();

     obj.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).build().perform();

 }


 public void scrollUpDown(){

   JavascriptExecutor js = (JavascriptExecutor) BaseClass.getDriver();
js.executeScript("window.scrollby");
}



public void windowHanding(){
    String currentWindowID =    BaseClass.getDriver().getWindowHandle();

    Set<String> allWindowIDS = BaseClass.getDriver().getWindowHandles();

    // then we will use loop to switch from one window to another window.
    BaseClass.getDriver().switchTo().window("");
}


    public void screenShot() throws IOException {
      TakesScreenshot ss = (TakesScreenshot)BaseClass.getDriver();
    File memoryLocation =    ss.getScreenshotAs(OutputType.FILE);
    //copy from memorylocation and paste in my screenshot folder

        FileHandler.copy(memoryLocation, new File("C:\\Users\\islam\\IdeaProjects\\Batch-10-cucumber-project\\src\\test\\resources\\ScreenshotFolder\\ss.png"));
    }



}