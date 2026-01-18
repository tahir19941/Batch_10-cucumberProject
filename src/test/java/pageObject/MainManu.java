package pageObject;

import config.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utility.CommonUtility;

import java.time.Duration;

public class MainManu {
    WebDriver driver;
    Actions action;

    public MainManu(WebDriver driver) {
        this.driver = driver;
         this.action= new Actions(driver);
    }


    WebDriverWait wait;

    By homePagePath=By.linkText("Home");  //linkText
    By practicePath=By.xpath("//a[text()='Practice']");
    By loginIconPath=By.xpath("//i[@class='fas fa-user']");
    By registration= By.xpath("//a[contains(text(),'Registration')]");
    By classNotePath = By.xpath("//a[text()='Class Notes']");
    By massagePath= By.xpath("//a[text()='Message']");
    By membersPath=By.linkText("Members");
    By noticesPath= By.xpath("//a[text()='Notices']");
    By profilePath= By.linkText("Profile");
    By blogsPath=By.xpath("//a[text()='Blogs']");
    By helpPath= By.linkText("Help");
    By schedulingPath = By.xpath("//a[text()='Scheduling']");

    public void clickOnHome(){
        driver.findElement(homePagePath).click();
    }


public void clickOnLoginIcon() {
    driver.findElement(loginIconPath).click();
    new WebDriverWait(driver, Duration.ofSeconds(10))
            .until(ExpectedConditions.urlContains("/login"));

}
public void registrationNavigate(){
       clickOnLoginIcon();
    CommonUtility.elementToBeVisible(driver.findElement(registration), 10);
       driver.findElement(registration).click();
}
// mouse hoverover,rightClick,dobuleClick,drag & drop,keyBordaction
    //arrow, copy_paste ===Actions Class

public void hoverOverClassNote(){
    WebElement classNoteElement = driver.findElement(classNotePath);
    action.moveToElement(classNoteElement).build().perform();
}
public void clickOnMassage(){
        driver.findElement(massagePath).click();
}

public void hoverOverOnMembers(){
 WebElement membersElement= driver.findElement(membersPath);
 action.moveToElement(membersElement).build().perform();
}

public void clickOnNotices(){
driver.findElement(noticesPath).click();
}
public void clickOnProfile(){
   driver.findElement(profilePath).click();
}

public void clickOnPractice(){
   driver.findElement(practicePath).click();
    }


 public void hoverOverOnBlogs(){
WebElement blogElement = driver.findElement(blogsPath);
action.moveToElement(blogElement).build().perform();
 }

 public void clickOnHelp(){
 driver.findElement(helpPath).click();

 }

public void clickOnScheduling(){
driver.findElement(schedulingPath).click();

}

}
