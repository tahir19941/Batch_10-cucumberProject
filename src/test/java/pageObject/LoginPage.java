package pageObject;

import config.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import utility.CommonUtility;

import java.time.Duration;
import java.util.List;

public class LoginPage {

WebDriver driver;

public LoginPage(WebDriver driver){
    this.driver=driver;
}
By userNamePath= By.xpath("//input[@class='um-form-field valid ']");
By userPasswordPath = By.xpath("//input[@name='user_password-44']");
By loginButtonPath= By.id("um-submit-btn");
By namePath=By.xpath("//span[contains(text(),'Upright Tech')]");
By yourAccountPath= By.xpath("//a[contains(text(), 'Your account')]");
By errorMassagePath= By.xpath("//div[@id='um-error-for-user_password-44']");
public void enterUserName(){
    List<WebElement>userName=driver.findElements(userNamePath);
            userName.get(0).sendKeys("TestUser");
}

public void enterPassword(){
  driver.findElement(userPasswordPath).sendKeys("Test@123");

    //WebElement userPassword=BaseClass.driver.findElement(By.xpath("/html/body/section/div/div/div/div[1]/div/div/div/form/div[1]/div/div[2]/div[2]/input"));// absolute X path
    // System.out.println("enter password");
}

    public void clickLoginButton() {
        CommonUtility.elementToBeClickable(loginButtonPath,5);
    driver.findElement(loginButtonPath).click();


//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));
//        WebElement loginButtonElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("um-submit-btn")));
//        loginButtonElement.click();
        //System.out.println("Click loginButton");
    }

//WebElement usernameElement=BaseClass.driver.findElement(By.id("username-44"));
    //usernameElement.sendKeys("testUser");
    //WebElement userName=BaseClass.driver.findElement(By.xpath("//input[@name='username-44']")); // relative xpath
    //userName.sendKeys("testUser");

   // List<WebElement> userName= BaseClass.grtDriver().findElements(By.xpath("//input[@class='um-form-field valid']")); // relative Xpath with Class attribute.
    //userName.get(0).sendKeys("TestUser");
    //System.out.println("enter username");


public void verifyLoginPage(){
String myNameText=driver.findElement(namePath).getText();
    System.out.println(myNameText);
    Assert.assertEquals(myNameText,"Upright Tech");
    String myAccountText=driver.findElement(yourAccountPath).getText();
    Assert.assertEquals(myAccountText,"Your Account");
 }

 public void enterValidOrInvalidUsername(String username){
    driver.findElement(userNamePath).sendKeys(username);
 }

public void validOrInvalidPassword(String password){
    driver.findElement(userPasswordPath).sendKeys(password);
}
public String errorMassage(){
//   String actualErrorText= driver.findElement(errorMassagePath).getText();
//    return actualErrorText;

    return driver.findElement(errorMassagePath).getText();
}


}

