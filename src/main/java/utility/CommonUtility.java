package utility;

import config.BaseClass;
import io.cucumber.java.Scenario;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

public class CommonUtility {


    // screenshot, webdriver wait, CaptureScreenshotOnFailure....

    public static void screenShot() throws IOException {
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        System.out.println(timeStamp);
        TakesScreenshot ss = (TakesScreenshot) BaseClass.getDriver();
        File memoryLocation = ss.getScreenshotAs(OutputType.FILE);
        FileHandler.copy(memoryLocation,
                new File("C:\\Users\\islam\\IdeaProjects\\Batch-10-cucumber-project\\src\\test\\resources\\ScreenshotFolder\\" +timeStamp + ".png"));
    }


        public static void elementToBeVisible(By locator, int timestamp){
            WebDriverWait wait = new WebDriverWait(BaseClass.getDriver(), Duration.ofSeconds(timestamp));
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
        }


    public static void elementToBeClickable(By locator, int timestamp){
        WebDriverWait wait = new WebDriverWait(BaseClass.getDriver(), Duration.ofSeconds(timestamp));
        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static void alertTobePresent(int timestamp){
        WebDriverWait wait = new WebDriverWait(BaseClass.getDriver(), Duration.ofSeconds(timestamp));
        wait.until(ExpectedConditions.alertIsPresent());
    }


}

