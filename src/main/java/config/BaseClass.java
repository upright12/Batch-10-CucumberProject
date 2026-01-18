package config;


import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;


public class BaseClass {

    private static WebDriver driver;
    static Properties prop;

    public static WebDriver getDriver() {
        return driver;
    }

    public static void setDriver() throws InterruptedException, IOException {

        loadEnv();

        if (prop.getProperty("browser").equals("chrome")) {
            WebDriverManager.chromedriver().setup(); // set up the latest version of Chromebrowser
            driver = new ChromeDriver(); // opening the chrome Browser
            String sessionId = ((RemoteWebDriver) driver).getSessionId().toString();
            System.out.println("Session id = " +sessionId);
        }
        else if (prop.getProperty("browser").equals("firefox")){
            WebDriverManager.firefoxdriver().setup(); // set up the latest version of Chromebrowser
            driver = new FirefoxDriver(); // opening the chrome Browser
            String sessionId = ((RemoteWebDriver) driver).getSessionId().toString();
            System.out.println("Session id = " +sessionId);
        }
        driver.manage().deleteAllCookies();
//        WebDriverManager.firefoxdriver().setup(); // set up the latest version of Firefoxbrowser
//        driver = new FirefoxDriver(); // opening the Firefox Browser


        driver.manage().window().maximize();
        // driver.manage().window().fullscreen();
        driver.get(prop.getProperty("Base_QA_URL"));
//        driver.navigate().to("https://www.macys.com");
//        driver.navigate().to("https://www.sephora.com");
//        // now go back previous site
//        driver.navigate().back();
//        Thread.sleep(4000);
//        driver.navigate().forward();
//        driver.navigate().refresh();
        /*
        difference between driver.get() vs driver.navigate().to()
     1.   if we have single site, we can use driver.get()
          if we have multiple site and to navigate we can use driver.navigate().to()

      2. driver.get() will wait until the page fully loaded.
         driver.navigate().to() will not wait till the page fully loaded

       3. driver.get() does not have back or forward method
          driver.navigate has those methods
         */

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    }

    public static void loadEnv() throws IOException {
// creating a connection with the env.properties file
        FileInputStream fis = new FileInputStream("C:\\Users\\islam\\IdeaProjects\\Batch-10-cucumber-project\\src\\main\\resources\\env.properties");
        // creating an object of the properties class
         prop = new Properties();
       // load the env properties data into the base class with the help of properties class
        prop.load(fis);

    }



}