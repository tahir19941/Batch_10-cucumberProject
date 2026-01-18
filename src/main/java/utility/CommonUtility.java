package utility;

import config.BaseClass;
import io.cucumber.java.Scenario;
import org.openqa.selenium.*;
import org.openqa.selenium.bidi.browsingcontext.Locator;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Scanner;

public class CommonUtility {

    //we keep here---
    // screenshots, webdriverWait,captureScreenshotOnFailure...



    public static void screenShot() throws IOException {
      // String testName = obj.getName();
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        System.out.println(timeStamp);
        TakesScreenshot ss = (TakesScreenshot) BaseClass.grtDriver();
        File memoryLocation = ss.getScreenshotAs(OutputType.FILE);
        FileHandler.copy(memoryLocation, new File("C:\\Users\\tahir\\IdeaProjects\\cucumber_project\\src\\test\\resources\\screenShotFolder"+timeStamp+".png"));

    }


 public static void elementToBeVisible(WebElement element, int timeStamp){
     WebDriverWait wait= new WebDriverWait(BaseClass.grtDriver(), Duration.ofSeconds(timeStamp));
wait.until(ExpectedConditions.visibilityOf(element));
    }

    public static void elementToBeClickable(By locator, int timeStamp){
        WebDriverWait wait= new WebDriverWait(BaseClass.grtDriver(), Duration.ofSeconds(timeStamp));
        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static void alertToBePresent(int timestamp){
     WebDriverWait wait= new WebDriverWait(BaseClass.grtDriver(),Duration.ofSeconds(timestamp));
     wait.until(ExpectedConditions.alertIsPresent());
    }



}
