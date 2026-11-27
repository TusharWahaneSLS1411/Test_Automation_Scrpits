package com.sodales.ztestrp.pages;
import org.openqa.selenium.*;
import com.sodales.webautomationexecution.Locators;
import org.openqa.selenium.interactions.Actions;
import io.qameta.allure.Step;
import java.util.List;
import com.sodales.webautomationexecution.DriverWait;

public class B_A_D_E_Dff_B_C_Ac_Login {

    WebElement input_idSIButton9;

    Locators locator;

    WebDriver driver;

    public B_A_D_E_Dff_B_C_Ac_Login(WebDriver driver, Locators locator) {
        this.locator = locator;
        this.driver = driver;
    }

    @Step("Click on the webelement input_idSIButton9")
    @com.epam.reportportal.annotations.Step("Click on the webelement input_idSIButton9")
    public void input_idSIButton9_click() {
        DriverWait wait = new DriverWait(driver, locator);
        wait.waitUntilElementWithLocatorIsClickable("input_idSIButton9", 30);
        driver.findElement(locator.getLocator("input_idSIButton9")).click();
    }
}
