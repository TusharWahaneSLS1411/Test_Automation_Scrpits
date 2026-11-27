package com.sodales.ztestrp.pages;
import org.openqa.selenium.*;
import com.sodales.webautomationexecution.Locators;
import org.openqa.selenium.interactions.Actions;
import io.qameta.allure.Step;
import java.util.List;
import com.sodales.webautomationexecution.DriverWait;

public class Shell_Home {

    WebElement span___tile15_title_inner;

    Locators locator;

    WebDriver driver;

    public Shell_Home(WebDriver driver, Locators locator) {
        this.locator = locator;
        this.driver = driver;
    }

    @Step("Get text of the webelement span___tile15_title_inner")
    @com.epam.reportportal.annotations.Step("Get text of the webelement span___tile15_title_inner")
    public String span___tile15_title_inner_getText() {
        waitForElementVisible("span___tile15_title_inner");
        return driver.findElement(locator.getLocator("span___tile15_title_inner")).getText().trim();
    }

    public void waitForElementVisible(String eleName) {
        DriverWait wait = new DriverWait(driver, locator);
        wait.waitUntilElementWithLocatorIsVisible(eleName, 30);
    }

    public void clickOnElement(WebElement ele) {
        Actions actions = new Actions(driver);
        try {
            actions.moveToElement(ele).click().build().perform();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", ele);
            ele.click();
        }
    }

    @Step("Click on the webelement span___tile15_title_inner")
    @com.epam.reportportal.annotations.Step("Click on the webelement span___tile15_title_inner")
    public void span___tile15_title_inner_Action_click() {
        DriverWait wait = new DriverWait(driver, locator);
        wait.waitUntilElementWithLocatorIsClickableWait("span___tile15_title_inner", 30);
        span___tile15_title_inner = driver.findElement(locator.getLocator("span___tile15_title_inner"));
        clickOnElement(span___tile15_title_inner);
    }
}
