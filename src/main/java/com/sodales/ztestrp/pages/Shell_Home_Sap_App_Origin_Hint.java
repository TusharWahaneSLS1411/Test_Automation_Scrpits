package com.sodales.ztestrp.pages;
import org.openqa.selenium.*;
import com.sodales.webautomationexecution.Locators;
import org.openqa.selenium.interactions.Actions;
import io.qameta.allure.Step;
import java.util.List;
import com.sodales.webautomationexecution.DriverWait;

public class Shell_Home_Sap_App_Origin_Hint {

    WebElement bdi___mbox_btn_0_BDI_content;

    WebElement div18_Sign_Out;

    WebElement span_userActionsMenuHeaderButton;

    Locators locator;

    WebDriver driver;

    public Shell_Home_Sap_App_Origin_Hint(WebDriver driver, Locators locator) {
        this.locator = locator;
        this.driver = driver;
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

    @Step("Click on the webelement span_userActionsMenuHeaderButton")
    @com.epam.reportportal.annotations.Step("Click on the webelement span_userActionsMenuHeaderButton")
    public void span_userActionsMenuHeaderButton_Action_click() {
        DriverWait wait = new DriverWait(driver, locator);
        wait.waitUntilElementWithLocatorIsClickableWait("span_userActionsMenuHeaderButton", 30);
        span_userActionsMenuHeaderButton = driver.findElement(locator.getLocator("span_userActionsMenuHeaderButton"));
        clickOnElement(span_userActionsMenuHeaderButton);
    }

    @Step("Get text of the webelement div18_Sign_Out")
    @com.epam.reportportal.annotations.Step("Get text of the webelement div18_Sign_Out")
    public String div18_Sign_Out_getText() {
        waitForElementVisible("div18_Sign_Out");
        return driver.findElement(locator.getLocator("div18_Sign_Out")).getText().trim();
    }

    public void waitForElementVisible(String eleName) {
        DriverWait wait = new DriverWait(driver, locator);
        wait.waitUntilElementWithLocatorIsVisible(eleName, 30);
    }

    @Step("Click on the webelement div18_Sign_Out")
    @com.epam.reportportal.annotations.Step("Click on the webelement div18_Sign_Out")
    public void div18_Sign_Out_Action_click() {
        DriverWait wait = new DriverWait(driver, locator);
        wait.waitUntilElementWithLocatorIsClickableWait("div18_Sign_Out", 30);
        div18_Sign_Out = driver.findElement(locator.getLocator("div18_Sign_Out"));
        clickOnElement(div18_Sign_Out);
    }

    @Step("Get text of the webelement bdi___mbox_btn_0_BDI_content")
    @com.epam.reportportal.annotations.Step("Get text of the webelement bdi___mbox_btn_0_BDI_content")
    public String bdi___mbox_btn_0_BDI_content_getText() {
        waitForElementVisible("bdi___mbox_btn_0_BDI_content");
        return driver.findElement(locator.getLocator("bdi___mbox_btn_0_BDI_content")).getText().trim();
    }

    @Step("Click on the webelement bdi___mbox_btn_0_BDI_content")
    @com.epam.reportportal.annotations.Step("Click on the webelement bdi___mbox_btn_0_BDI_content")
    public void bdi___mbox_btn_0_BDI_content_Action_click() {
        DriverWait wait = new DriverWait(driver, locator);
        wait.waitUntilElementWithLocatorIsClickableWait("bdi___mbox_btn_0_BDI_content", 30);
        bdi___mbox_btn_0_BDI_content = driver.findElement(locator.getLocator("bdi___mbox_btn_0_BDI_content"));
        clickOnElement(bdi___mbox_btn_0_BDI_content);
    }
}
