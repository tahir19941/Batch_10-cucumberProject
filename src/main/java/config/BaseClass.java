package config;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;


public class BaseClass {

    private static WebDriver driver;
    static  Properties prop;

    public static WebDriver grtDriver(){
    return  driver;
};


public static void setDriver() throws InterruptedException, IOException {

    loadEnv();

   if (prop.getProperty("browser").equals("chrome")){
       WebDriverManager.chromedriver().setup(); // set up the latest version of chrome browser.
       driver = new ChromeDriver();
       String sessionId = ((RemoteWebDriver)driver).getSessionId().toString();
       System.out.println("Session ID = " + sessionId);


   }

   else if (prop.getProperty("browser").equals("firefox")){


   WebDriverManager.firefoxdriver().setup();
        driver = new FirefoxDriver();  //open with firefox browser
   }
    driver.manage().deleteAllCookies();

    //WebDriverManager.edgedriver().setup();
    //driver= new EdgeDriver();

    driver.manage().window().maximize();
     // driver.manage().window().fullscreen();




    // driver.get("https://demoqa.com/automation-practice-form");
    //  driver.get("https://parabank.parasoft.com/parabank/register.htm");
  //  driver.get("https://demo.guru99.com/test/newtours/register.php");

    driver.get(prop.getProperty("Base_QA_URL"));

//      driver.navigate().to("https://www.target.com");
//      driver.navigate().to("https://www.sephora.com");
//
//      driver.navigate().back();  //now going back to previous site
//      Thread.sleep(4000); // it will stay on that specific page for specified seconds
//
//    driver.navigate().forward();  // moving forward sites.
//    driver.navigate().refresh();   //to refresh the page.


    /*
    1. if we have to visit one website we can use driver.get()
    if we have to visit multiple website we can use driver.navigate()

    2. driver.get() wait until the page fully loaded.
    driver. navigate(). to() will not wait till the page fully loaded.

    3. driver.get() does not have back or forward method
    driver . navigate has those methods
     */

    //requirement is--there should be a little of the log in page.
     //title- uprightforum.tech

    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));



}
public static void loadEnv() throws IOException {
    // creating connection with env.properties file

    FileInputStream fis=new FileInputStream("C:\\Users\\tahir\\IdeaProjects\\cucumber_project\\src\\main\\resources\\enviorment.properties");

 //creating an object of the properties class

     prop = new Properties();
    // load the env.properties data into base class
    prop.load(fis);
}


}
