

import config.BaseClass;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.*;
import org.openqa.selenium.devtools.v136.page.model.Screenshot;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

import java.io.File;
import java.io.IOException;
import java.util.Set;

public class Practice {

// how to handle drop do

    public void dropdown(){
        //take dropdown xpath
        WebElement dd = BaseClass.grtDriver().findElement(By.xpath("//select[@id='fas;fijas']"));

        Select obj = new Select(dd);
        obj.selectByIndex(5);
        obj.selectByValue("um-student");
    }

    public void alert(){
        Alert obj = BaseClass.grtDriver().switchTo().alert();
        String myText = obj.getText();
        obj.accept(); //to say yes to alert
        //   obj.dismiss(); //to say No to alert
    }

    //another Way to handle alert:
    public void alert2(){
        BaseClass.grtDriver().switchTo().alert().accept();
        // to accept the alert

        BaseClass.grtDriver().switchTo().alert().dismiss();
        //to  deny the alert

        BaseClass.grtDriver().switchTo().alert().getText();
        // to get the text from alert


    }

    public void actions(){
        //hover over:
        WebElement classNotePath = BaseClass.grtDriver().findElement(By.xpath("" ));
        Actions obj = new Actions(BaseClass.grtDriver());
        obj.moveToElement(classNotePath).build().perform();// hover over

        obj.contextClick(classNotePath).build().perform(); //Right-click
        obj.doubleClick(classNotePath).build().perform(); //double-click

        // obj.dragAndDrop((" "," ").build().perform(); //drag & drop, needs 2 x-path

        obj.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).build().perform(); //for ctrl-C, copy
        obj.keyDown(Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL).build().perform(); //for ctrl-V, paste

    }

    public void scrollUpDown(){
        JavascriptExecutor js = (JavascriptExecutor) BaseClass.grtDriver();
        /*(JavascriptExecutor)is 1 interface, BaseClass is another interface and getDriver is also another interface
        So we are using type-casting() with Javascript to enforce it here.
         */
        js.executeScript("window.scrollby");
    }

    public void windowHandling(){
        String currentWindowID = BaseClass.grtDriver().getWindowHandle(); //to get 1 window ID
// click somewhere and new window open
        Set<String> allWindowIDs = BaseClass.grtDriver().getWindowHandles(); //to get multiple window ID

        //then we will use loop to switch from 1 window to another window
        BaseClass.grtDriver().switchTo().window("ID");
    }

public void takeScreenShot() throws IOException {
// to take screenshots

    TakesScreenshot ss = (TakesScreenshot)BaseClass.grtDriver(); //using TakesScreenshot interface and typecasting it as BaseClass is also needed
    File memoryLocation = ss.getScreenshotAs(OutputType.FILE); //first saving screenshots in memoryLocation File
//copy from memoryLocation and paste in my screenshot folder under resources

    FileHandler.copy(memoryLocation, new File("C:\\Users\\tahir\\IdeaProjects\\cucumber_project\\src\\test\\resources\\screenshotFolder\\ss.png"));
//Add ss.png for single screenshot after copying the file path
// for multiple ss for different functionalities, add timestamp and test name .jpeg at the end

}

}








