package pageObject;

import config.BaseClass;
import io.cucumber.java.en.When;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import utility.CommonUtility;

import java.util.Objects;
import java.util.Set;

public class PracticePage1 {


    WebDriver driver;
    WebElement checkboxElement1;
    WebElement checkboxElement2;
    WebElement radioButton1Element;
    WebElement radioButton2Element;
    WebElement radioButton3Element;

    // Constructor with 30 sec wait
    public PracticePage1(WebDriver driver) {
        this.driver = driver;

        //I used there explicit wait
        //Adds a 30-second explicit wait for every element
    }

    By radio1 = By.xpath("//input[@id='exampleRadios1']");
    By radio2 = By.xpath("//input[@id='exampleRadios2']");
    By radio3 = By.xpath("//input[@id='exampleRadios3']");
    By checkbox1 = By.xpath("//input[@id='defaultCheck1']");
    By checkbox2 = By.xpath("//input[@id='defaultCheck2']");
    By hoverOverButton = By.xpath("//button[contains(@class,'dropdown-toggle')]");
    By dropdownMenu = By.xpath("//div[contains(@class,'dropdown-menu')]");


    By checkButton = By.xpath("//button[@id='checkBtn']");


    //-----------------------------Radio------------------------
    public void verifyRadio1AutoSelected() {
        // use webelement...
        // assertion...
        radioButton1Element = driver.findElement(radio1);
        Assert.assertTrue(radioButton1Element.isSelected());
    }

    public void selectAndVerifyRadio2() {
        // select radio2
        // verify selection of radio2
        radioButton2Element = driver.findElement(radio2);
        radioButton2Element.click();
        Assert.assertTrue(radioButton2Element.isSelected());
    }

    public void verifyDeselectRadio1() {
        //assertion
        Assert.assertFalse(radioButton1Element.isSelected());
    }

    public void selectandVerifyRadio3() {
        // selection radio3
        // Assertion
        radioButton3Element = driver.findElement(radio3);
        radioButton3Element.click();
        Assert.assertTrue(radioButton3Element.isSelected());

    }

    public void verifyDeselectRadio2() {
        //Assertion
        Assert.assertFalse(radioButton2Element.isSelected());
    }


    //-----------------------------Checkbox------------------------
    public void checkCheckbox1() {
        checkboxElement1 = driver.findElement(checkbox1);
        checkboxElement1.click();
    }

    public void verifyCheckbox1Selected() {
        Assert.assertTrue(checkboxElement1.isSelected());
    }

    public void deselectCheckbox1() {
        checkboxElement1.click();
    }

    public void verifyDeselectCheckbox1() {
        Assert.assertFalse(checkboxElement1.isSelected());
    }

    public void checkCheckbox2() {
        checkboxElement2 = driver.findElement(checkbox2);
        checkboxElement2.click();
    }

    public void verifyCheckbox2Selected() {
        Assert.assertTrue(checkboxElement2.isSelected());
    }

    public void uncheckCheckbox2() {
        checkboxElement2.click();

    }

    public void verifyDeselectCheckbox2() {
        Assert.assertFalse(checkboxElement2.isSelected());
    }

    //-----------------------------Mouse Hover------------------------
    public void mouseHover() {
        Actions actions = new Actions(driver);
        CommonUtility.elementToBeVisible(driver.findElement(hoverOverButton), 5);
        WebElement button = driver.findElement(hoverOverButton);

        try {
            actions.moveToElement(button).build().perform();
        } catch (Exception e) {

            System.out.println(e);
        }
        System.out.println("hello");

    }

//    public void mouseHover() {
//        Actions actions = new Actions(driver);
//        WebElement button = driver.findElement(By.xpath("//button[contains(@class,'dropdown-toggle')]"));
//        actions.moveToElement(button).pause(Duration.ofMillis(300)).perform();
//        WebElement menu = new WebDriverWait(driver, Duration.ofSeconds(5))
//        .until(ExpectedConditions.visibilityOfElementLocated(dropdownMenu));
//        Assert.assertTrue(menu.isDisplayed(), "Dropdown menu not visible on hover!");
//        System.out.println("Dropdown visible on hover: " + menu.isDisplayed());
//    }

    //-----------------------------Alert------------------------
    By inputBox = By.xpath("//input[@id='inputArea']");
    By tryItButtonPath = By.xpath("//button[@id='alertBtn']");
    By confirmButton = By.xpath("//button[@id='confirmBtn']");

    public void enterName() {
        CommonUtility.elementToBeVisible(driver.findElement(inputBox), 10);
        // driver.findElement(inputBox).clear();
        driver.findElement(inputBox).sendKeys("Fahid");
    }

    public void clickTryITButtonVerifyTextAccept() {
        driver.findElement(tryItButtonPath).click();
        //CommonUtility.alertToBePresent(10);
        String myActualAlertText = driver.switchTo().alert().getText();
        String expectedAlertText = "Hello Fahid, share this practice page and share your knowledge";
        Assert.assertEquals(myActualAlertText, expectedAlertText, "Alert Error");
        driver.switchTo().alert().accept();
    }

    public void clickConfirmButtonAndVerifyText() {
        driver.findElement(confirmButton).click();
        CommonUtility.alertToBePresent(5);
        String myAlertText2 = driver.switchTo().alert().getText();
        String expectedAlertText2 = "Hello Fahid, Are you sure you want to confirm?";
        Assert.assertEquals(myAlertText2, expectedAlertText2, "Alert message did not match!");
    }

    public void selectCancelAlert() {
        driver.switchTo().alert().dismiss();
    }

    //-----------------------------Drop Down------------------------
    By dropdown = By.xpath("//select[@class='form-control']");
    Select sel;

    public void selectDDOption1() {
        sel = new Select(driver.findElement(dropdown));
        int numberOfOption = sel.getOptions().size();
        System.out.println(numberOfOption);
        sel.selectByVisibleText("Option 1");
    }

    public void verifySelectOption1() {
        String option1Text = sel.getFirstSelectedOption().getText();
        Assert.assertEquals(option1Text, "Option 1");
    }

    public void selectDDOption2() {

        sel.selectByIndex(2);

    }

    public void verifySelectOption2() {
        String option2Text = sel.getFirstSelectedOption().getText();
        Assert.assertEquals(option2Text, "Option 2");
    }


    public void selectDDOption3() {

        sel.selectByValue("option 3");

    }

    public void verifySelectOption3() {
        String option3Text = sel.getFirstSelectedOption().getText();
        Assert.assertEquals(option3Text, "Option 3");
    }

    //...................Wait................................

    By clickHereButton = By.xpath("//button[@onclick='showData()']");
    By displayTxtApi = By.xpath("//p[text()='Api Testing']");

    public void clickOnClickHere() {
//        WebElement clickHereElement = driver.findElement(clickHereButton);
//        clickHereElement.click();
        //or

        driver.findElement(clickHereButton).click();
        //WebElement apiTextElement=driver.findElement(displayTxtApi);
        //CommonUtility.elementToBeVisible(apiTextElement,10);
        //Or

        CommonUtility.elementToBeVisible(driver.findElement(displayTxtApi), 10);
        String displayText = driver.findElement(displayTxtApi).getText();
        Assert.assertEquals(displayText, "Api Testing");
    }

    //............... Element display..............
    By clickItButton = By.xpath("//div[contains(text(),'click it')]");
    By displayTextUpright = By.xpath("//div[normalize-space(text())='upright solutions']");

    public void elementDisplayClickIt() {
        driver.findElement(clickItButton).click();
        CommonUtility.elementToBeVisible(driver.findElement(displayTextUpright), 5);
        String displayText2 = driver.findElement(displayTextUpright).getText();
        SoftAssert soft = new SoftAssert();
        soft.assertEquals(displayText2, "upright solutions");
        //  Assert.assertEquals(displayText2,"upright solutions");
    }

    //.................open new window...............

    By openWindowBtn = By.xpath("//button[contains(text(), 'open window')]");
    By homeSearchPath=By.xpath("//input[@name='s']");
    By expanderPath = By.xpath("//div[@id = 'expander']");

  String firstWindowID;

    public void clickOpenWindow() {
        firstWindowID= driver.getWindowHandle();

        System.out.println("First windowID = " + firstWindowID);
        driver.findElement(openWindowBtn).click();

    }

    public void verifyTextInNewWindow() {
        // switch new window
        Set <String> multipleWindowId = driver.getWindowHandles();
        for (String m : multipleWindowId) {
            if (!m.equals(firstWindowID)){
                driver.switchTo().window(m);
            }

        }
    driver.findElement(homeSearchPath).sendKeys("Java");
//Actions action= new Actions(driver);
        driver.findElement(homeSearchPath).sendKeys(Keys.ENTER);

    }
public void switchFirstWindow(){
        driver.switchTo().window(firstWindowID);
        driver.findElement(expanderPath).click();

}


//   ............Iframe click on accounts...............

By accountPath = By.linkText("Account");
//By framePath = By.xpath("//iframe[@src = 'https://uprightautomation.online/']");
By mobileNav = By.xpath("//a[@class='mobile-nav__toggler']");

public void clickOnAccount() throws InterruptedException {
    JavascriptExecutor obj = (JavascriptExecutor) driver;
    obj.executeScript("window.scrollBy(0,400)");
    Thread.sleep(5000);
    driver.switchTo().frame(0);
    CommonUtility.elementToBeClickable(mobileNav, 10);
       driver.findElement(mobileNav).click();
       Thread.sleep(3000);
       //driver.switchTo().frame(driver.findElement(framePath));
        WebElement accountElement = driver.findElement(accountPath);
        Thread.sleep(10000);
        Actions action = new Actions(driver);
        action.moveToElement(accountElement).build().perform();

        //to get out from the frame
        //............................
        // driver.switchTo().defaultContent();

    }






}







