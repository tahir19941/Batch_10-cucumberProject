package pageObject;

import config.BaseClass;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import utility.CommonUtility;

import java.time.Duration;
import java.util.List;

import static config.BaseClass.grtDriver;

public class RegistrationPage {
    WebDriver driver;
    WebDriverWait wait;

    public RegistrationPage(WebDriver driver){
       this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

   }



   // List<WebElement> inputElements= driver.findElements(By.xpath("//input[@class='form-control']"));

By firstNamePath=By.xpath("//input[@name = 'your-first-name']");
    By userNamePath= By.xpath("//input[@name ='your-username']");
By classPath= By.xpath("//input[@class='form-control']");
By emailId= By.name("your-email");
By confirmPassword= By.xpath("//input[@name='your-confirm-password']");
By selectPath=By.xpath("//select[@id='your-account-type']");
By selectCountry=By.cssSelector("span#select2-your-country-container");
By registerButton=By.xpath("//button[@type='submit']");
    public void enterUserName(){

        BaseClass.grtDriver().findElement(userNamePath).sendKeys("Fahid134");
    }

    public void enterFirstName(){
        CommonUtility.elementToBeVisible(driver.findElement(userNamePath),5);

        BaseClass.grtDriver().findElement(firstNamePath).sendKeys("Fahid");

    }
public void enterLastName(){
    List<WebElement> lastName= BaseClass.grtDriver().findElements(classPath);
    lastName.get(2).sendKeys("chowdhury");
    }

   public void enterEmail(){
       BaseClass.grtDriver().findElement(emailId)
       .sendKeys("rafi@gmail.com");
   }

public void enterPassword(){
        List<WebElement>password=BaseClass.grtDriver().findElements(classPath);
        password.get(4).sendKeys("Rafi@123");
    }

 public void enterConfirmPassword(){
     BaseClass.grtDriver().findElement(confirmPassword)
              .sendKeys("Rafi@123");
 }

 public void selectType(){
     WebElement accountType= BaseClass.grtDriver().findElement(selectPath);
     Select obj1 = new Select(accountType);
     obj1.selectByContainsVisibleText("Teacher");
 }
public void selectCountry() throws InterruptedException {
    JavascriptExecutor obj = (JavascriptExecutor) driver;
    obj.executeScript("window.scrollBy(0,800)");
        WebElement countryDropdown = driver.findElement(selectCountry);
    countryDropdown.click();

    // Wait until the search box appears
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.cssSelector("input.select2-search__field")));

    // Type the country name
    searchBox.sendKeys("Bangladesh");
    Thread.sleep(5000);
    // Press Enter to confirm selection
    searchBox.sendKeys(Keys.ENTER);

}
    public void verifyFirstNameField(){
       // Assert.assertTrue(inputElements.get(1).isDisplayed(), "not true");

    }



public void clickRegisterButton() throws InterruptedException {
//    WebElement element = driver.findElement(registerButton);
//        JavascriptExecutor obj = (JavascriptExecutor) driver;
//    //obj.executeScript("window.scrollBy(0,500)");
//    obj.executeAsyncScript("arguments[0].scrollIntoView(true);", element);
//
driver.findElement(registerButton).click();

}

public void alert() {
    wait.until(ExpectedConditions.alertIsPresent());
        String myAlertText = grtDriver().switchTo().alert().getText();
    System.out.println(myAlertText);
    grtDriver().switchTo().alert().accept();
    //driver.switchTo().alert().dismiss(); // to cancel the popup

}

}
