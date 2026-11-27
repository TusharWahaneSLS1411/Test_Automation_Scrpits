package com.sodales.ztestrp.pages;
import org.openqa.selenium.*;
import com.sodales.webautomationexecution.Locators;
import org.openqa.selenium.interactions.Actions;
import io.qameta.allure.Step;
import java.util.List;
import com.sodales.webautomationexecution.DriverWait;

public class B_A_D_E_Dff_B_C_Ac_Saml {

    WebElement input_idSIButton9;

    WebElement input_i0118;

    WebElement input_i0116;

    Locators locator;

    WebDriver driver;

    public B_A_D_E_Dff_B_C_Ac_Saml(WebDriver driver, Locators locator) {
        this.locator = locator;
        this.driver = driver;
    }

    @Step("Click on the webelement input_i0116")
    @com.epam.reportportal.annotations.Step("Click on the webelement input_i0116")
    public void input_i0116_click() {
        DriverWait wait = new DriverWait(driver, locator);
        wait.waitUntilElementWithLocatorIsClickable("input_i0116", 30);
        driver.findElement(locator.getLocator("input_i0116")).click();
    }

    @Step("Send the value user1@sodalessolutions.com to the webelement input_i0116")
    @com.epam.reportportal.annotations.Step("Send the value user1@sodalessolutions.com to the webelement input_i0116")
    public void input_i0116_sendKeys(String val) {
        driver.findElement(locator.getLocator("input_i0116")).sendKeys(Keys.END, Keys.SHIFT, Keys.HOME, Keys.BACK_SPACE);
        driver.findElement(locator.getLocator("input_i0116")).sendKeys(val);
    }

    public String input_i0116_GetAttribute() {
        return driver.findElement(locator.getLocator("input_i0116")).getAttribute("value");
    }

    @Step("Send the value cmFu=EjMzA0clxWYk92UZG9t to the webelement input_i0118")
    @com.epam.reportportal.annotations.Step("Send the value cmFu=EjMzA0clxWYk92UZG9t to the webelement input_i0118")
    public void input_i0118_sendKeys(String val) {
        driver.findElement(locator.getLocator("input_i0118")).sendKeys(Keys.END, Keys.SHIFT, Keys.HOME, Keys.BACK_SPACE);
        driver.findElement(locator.getLocator("input_i0118")).sendKeys(val);
    }

    public String input_i0118_GetAttribute() {
        return driver.findElement(locator.getLocator("input_i0118")).getAttribute("value");
    }

    @Step("Click on the webelement input_idSIButton9")
    @com.epam.reportportal.annotations.Step("Click on the webelement input_idSIButton9")
    public void input_idSIButton9_click() {
        DriverWait wait = new DriverWait(driver, locator);
        wait.waitUntilElementWithLocatorIsClickable("input_idSIButton9", 30);
        driver.findElement(locator.getLocator("input_idSIButton9")).click();
    }
}
