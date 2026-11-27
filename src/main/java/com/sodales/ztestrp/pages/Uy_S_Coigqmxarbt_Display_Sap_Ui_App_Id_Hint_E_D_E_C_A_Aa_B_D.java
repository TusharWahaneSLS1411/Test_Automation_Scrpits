package com.sodales.ztestrp.pages;
import org.openqa.selenium.*;
import com.sodales.webautomationexecution.Locators;
import org.openqa.selenium.interactions.Actions;
import io.qameta.allure.Step;
import java.util.List;
import com.sodales.webautomationexecution.DriverWait;

public class Uy_S_Coigqmxarbt_Display_Sap_Ui_App_Id_Hint_E_D_E_C_A_Aa_B_D {

    WebElement span___mbox_btn_0_inner;

    WebElement span___button452_inner;

    WebElement bdi___button450_BDI_content;

    WebElement bdi___button77_BDI_content;

    WebElement span___item163_titleText;

    WebElement span___box49_arrow;

    WebElement span___item141_titleText;

    WebElement span___box48_arrow;

    WebElement span___item132_titleText;

    WebElement span___box47_arrow;

    WebElement span___item122_titleText;

    WebElement span___box46_arrow;

    WebElement span___item112_titleText;

    WebElement span___box45_arrow;

    WebElement span343_Near_Miss;

    WebElement input___input43___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_inner;

    WebElement span___item79_titleText;

    WebElement span___box11___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_arrow;

    WebElement div333_Aarika_Ipwell;

    WebElement span___input32___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_vhi;

    WebElement span___item73_titleText;

    WebElement span___box10___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_arrow;

    WebElement textarea___area2_inner;

    WebElement span___item72___clone149_titleText;

    WebElement span___input21_vhi;

    WebElement bdi___picker5_OK_BDI_content;

    WebElement span174_sap;

    WebElement span58_13;

    WebElement span98_sap;

    WebElement span___item5_titleText;

    WebElement span___xmlview0___id_WORKLIST_SELECT_INCIDENT_LABEL_arrow;

    Locators locator;

    WebDriver driver;

    public Uy_S_Coigqmxarbt_Display_Sap_Ui_App_Id_Hint_E_D_E_C_A_Aa_B_D(WebDriver driver, Locators locator) {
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

    @Step("Click on the webelement span___xmlview0___id_WORKLIST_SELECT_INCIDENT_LABEL_arrow")
    @com.epam.reportportal.annotations.Step("Click on the webelement span___xmlview0___id_WORKLIST_SELECT_INCIDENT_LABEL_arrow")
    public void span___xmlview0___id_WORKLIST_SELECT_INCIDENT_LABEL_arrow_Action_click() {
        DriverWait wait = new DriverWait(driver, locator);
        wait.waitUntilElementWithLocatorIsClickableWait("span___xmlview0___id_WORKLIST_SELECT_INCIDENT_LABEL_arrow", 30);
        span___xmlview0___id_WORKLIST_SELECT_INCIDENT_LABEL_arrow = driver.findElement(locator.getLocator("span___xmlview0___id_WORKLIST_SELECT_INCIDENT_LABEL_arrow"));
        clickOnElement(span___xmlview0___id_WORKLIST_SELECT_INCIDENT_LABEL_arrow);
    }

    @Step("Get text of the webelement span___item5_titleText")
    @com.epam.reportportal.annotations.Step("Get text of the webelement span___item5_titleText")
    public String span___item5_titleText_getText() {
        waitForElementVisible("span___item5_titleText");
        return driver.findElement(locator.getLocator("span___item5_titleText")).getText().trim();
    }

    public void waitForElementVisible(String eleName) {
        DriverWait wait = new DriverWait(driver, locator);
        wait.waitUntilElementWithLocatorIsVisible(eleName, 30);
    }

    @Step("Click on the webelement span___item5_titleText")
    @com.epam.reportportal.annotations.Step("Click on the webelement span___item5_titleText")
    public void span___item5_titleText_Action_click() {
        DriverWait wait = new DriverWait(driver, locator);
        wait.waitUntilElementWithLocatorIsClickableWait("span___item5_titleText", 30);
        span___item5_titleText = driver.findElement(locator.getLocator("span___item5_titleText"));
        clickOnElement(span___item5_titleText);
    }

    @Step("Click on the webelement span98_sap")
    @com.epam.reportportal.annotations.Step("Click on the webelement span98_sap")
    public void span98_sap_Action_click() {
        DriverWait wait = new DriverWait(driver, locator);
        wait.waitUntilElementWithLocatorIsClickableWait("span98_sap", 30);
        span98_sap = driver.findElement(locator.getLocator("span98_sap"));
        clickOnElement(span98_sap);
    }

    @Step("Get text of the webelement span58_13")
    @com.epam.reportportal.annotations.Step("Get text of the webelement span58_13")
    public String span58_13_getText() {
        return String.valueOf(java.time.LocalDate.now().getDayOfMonth());
    }

    @Step("Click on the webelement span58_13")
    @com.epam.reportportal.annotations.Step("Click on the webelement span58_13")
    public void span58_13_Action_click() {
        DriverWait wait = new DriverWait(driver, locator);
        String currentDate = java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd"));
        driver.findElements(org.openqa.selenium.By.xpath("//div[contains(@class,'sapUiCalItem') and @data-sap-day='" + currentDate + "']")).stream().filter(org.openqa.selenium.WebElement::isDisplayed).findFirst().orElseThrow(() -> new RuntimeException("Current date not found in SAP date picker: " + currentDate)).click();
    }

    @Step("Click on the webelement span174_sap")
    @com.epam.reportportal.annotations.Step("Click on the webelement span174_sap")
    public void span174_sap_Action_click() {
        DriverWait wait = new DriverWait(driver, locator);
        wait.waitUntilElementWithLocatorIsClickableWait("span174_sap", 30);
        span174_sap = driver.findElement(locator.getLocator("span174_sap"));
        clickOnElement(span174_sap);
    }

    @Step("Get text of the webelement bdi___picker5_OK_BDI_content")
    @com.epam.reportportal.annotations.Step("Get text of the webelement bdi___picker5_OK_BDI_content")
    public String bdi___picker5_OK_BDI_content_getText() {
        waitForElementVisible("bdi___picker5_OK_BDI_content");
        return driver.findElement(locator.getLocator("bdi___picker5_OK_BDI_content")).getText().trim();
    }

    @Step("Click on the webelement bdi___picker5_OK_BDI_content")
    @com.epam.reportportal.annotations.Step("Click on the webelement bdi___picker5_OK_BDI_content")
    public void bdi___picker5_OK_BDI_content_Action_click() {
        DriverWait wait = new DriverWait(driver, locator);
        wait.waitUntilElementWithLocatorIsClickableWait("bdi___picker5_OK_BDI_content", 30);
        bdi___picker5_OK_BDI_content = driver.findElement(locator.getLocator("bdi___picker5_OK_BDI_content"));
        clickOnElement(bdi___picker5_OK_BDI_content);
    }

    @Step("Click on the webelement span___input21_vhi")
    @com.epam.reportportal.annotations.Step("Click on the webelement span___input21_vhi")
    public void span___input21_vhi_Action_click() {
        DriverWait wait = new DriverWait(driver, locator);
        wait.waitUntilElementWithLocatorIsClickableWait("span___input21_vhi", 30);
        span___input21_vhi = driver.findElement(locator.getLocator("span___input21_vhi"));
        clickOnElement(span___input21_vhi);
    }

    @Step("Get text of the webelement span___item72___clone149_titleText")
    @com.epam.reportportal.annotations.Step("Get text of the webelement span___item72___clone149_titleText")
    public String span___item72___clone149_titleText_getText() {
        waitForElementVisible("span___item72___clone149_titleText");
        return driver.findElement(locator.getLocator("span___item72___clone149_titleText")).getText().trim();
    }

    @Step("Click on the webelement span___item72___clone149_titleText")
    @com.epam.reportportal.annotations.Step("Click on the webelement span___item72___clone149_titleText")
    public void span___item72___clone149_titleText_Action_click() {
        DriverWait wait = new DriverWait(driver, locator);
        wait.waitUntilElementWithLocatorIsClickableWait("span___item72___clone149_titleText", 30);
        span___item72___clone149_titleText = driver.findElement(locator.getLocator("span___item72___clone149_titleText"));
        clickOnElement(span___item72___clone149_titleText);
    }

    @Step("Send the value test to the webelement textarea___area2_inner")
    @com.epam.reportportal.annotations.Step("Send the value test to the webelement textarea___area2_inner")
    public void textarea___area2_inner_sendKeys(String val) {
        driver.findElement(locator.getLocator("textarea___area2_inner")).sendKeys(Keys.END, Keys.SHIFT, Keys.HOME, Keys.BACK_SPACE);
        driver.findElement(locator.getLocator("textarea___area2_inner")).sendKeys(val);
    }

    public String textarea___area2_inner_GetAttribute() {
        return driver.findElement(locator.getLocator("textarea___area2_inner")).getAttribute("value");
    }

    @Step("Click on the webelement span___box10___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_arrow")
    @com.epam.reportportal.annotations.Step("Click on the webelement span___box10___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_arrow")
    public void span___box10___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_arrow_Action_click() {
        DriverWait wait = new DriverWait(driver, locator);
        wait.waitUntilElementWithLocatorIsClickableWait("span___box10___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_arrow", 30);
        span___box10___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_arrow = driver.findElement(locator.getLocator("span___box10___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_arrow"));
        clickOnElement(span___box10___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_arrow);
    }

    @Step("Get text of the webelement span___item73_titleText")
    @com.epam.reportportal.annotations.Step("Get text of the webelement span___item73_titleText")
    public String span___item73_titleText_getText() {
        waitForElementVisible("span___item73_titleText");
        return driver.findElement(locator.getLocator("span___item73_titleText")).getText().trim();
    }

    @Step("Click on the webelement span___item73_titleText")
    @com.epam.reportportal.annotations.Step("Click on the webelement span___item73_titleText")
    public void span___item73_titleText_Action_click() {
        DriverWait wait = new DriverWait(driver, locator);
        wait.waitUntilElementWithLocatorIsClickableWait("span___item73_titleText", 30);
        span___item73_titleText = driver.findElement(locator.getLocator("span___item73_titleText"));
        clickOnElement(span___item73_titleText);
    }

    @Step("Click on the webelement span___input32___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_vhi")
    @com.epam.reportportal.annotations.Step("Click on the webelement span___input32___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_vhi")
    public void span___input32___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_vhi_Action_click() {
        DriverWait wait = new DriverWait(driver, locator);
        wait.waitUntilElementWithLocatorIsClickableWait("span___input32___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_vhi", 30);
        span___input32___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_vhi = driver.findElement(locator.getLocator("span___input32___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_vhi"));
        clickOnElement(span___input32___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_vhi);
    }

    @Step("Get text of the webelement div333_Aarika_Ipwell")
    @com.epam.reportportal.annotations.Step("Get text of the webelement div333_Aarika_Ipwell")
    public String div333_Aarika_Ipwell_getText() {
        waitForElementVisible("div333_Aarika_Ipwell");
        return driver.findElement(locator.getLocator("div333_Aarika_Ipwell")).getText().trim();
    }

    @Step("Click on the webelement div333_Aarika_Ipwell")
    @com.epam.reportportal.annotations.Step("Click on the webelement div333_Aarika_Ipwell")
    public void div333_Aarika_Ipwell_Action_click() {
        DriverWait wait = new DriverWait(driver, locator);
        wait.waitUntilElementWithLocatorIsClickableWait("div333_Aarika_Ipwell", 30);
        div333_Aarika_Ipwell = driver.findElement(locator.getLocator("div333_Aarika_Ipwell"));
        clickOnElement(div333_Aarika_Ipwell);
    }

    @Step("Click on the webelement span___box11___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_arrow")
    @com.epam.reportportal.annotations.Step("Click on the webelement span___box11___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_arrow")
    public void span___box11___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_arrow_Action_click() {
        DriverWait wait = new DriverWait(driver, locator);
        wait.waitUntilElementWithLocatorIsClickableWait("span___box11___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_arrow", 30);
        span___box11___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_arrow = driver.findElement(locator.getLocator("span___box11___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_arrow"));
        clickOnElement(span___box11___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_arrow);
    }

    @Step("Get text of the webelement span___item79_titleText")
    @com.epam.reportportal.annotations.Step("Get text of the webelement span___item79_titleText")
    public String span___item79_titleText_getText() {
        waitForElementVisible("span___item79_titleText");
        return driver.findElement(locator.getLocator("span___item79_titleText")).getText().trim();
    }

    @Step("Click on the webelement span___item79_titleText")
    @com.epam.reportportal.annotations.Step("Click on the webelement span___item79_titleText")
    public void span___item79_titleText_Action_click() {
        DriverWait wait = new DriverWait(driver, locator);
        wait.waitUntilElementWithLocatorIsClickableWait("span___item79_titleText", 30);
        span___item79_titleText = driver.findElement(locator.getLocator("span___item79_titleText"));
        clickOnElement(span___item79_titleText);
    }

    @Step("Click on the webelement input___input43___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_inner")
    @com.epam.reportportal.annotations.Step("Click on the webelement input___input43___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_inner")
    public void input___input43___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_inner_click() {
        DriverWait wait = new DriverWait(driver, locator);
        wait.waitUntilElementWithLocatorIsClickable("input___input43___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_inner", 30);
        driver.findElement(locator.getLocator("input___input43___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_inner")).click();
    }

    @Step("Send the value test to the webelement input___input43___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_inner")
    @com.epam.reportportal.annotations.Step("Send the value test to the webelement input___input43___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_inner")
    public void input___input43___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_inner_sendKeys(String val) {
        driver.findElement(locator.getLocator("input___input43___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_inner")).sendKeys(Keys.END, Keys.SHIFT, Keys.HOME, Keys.BACK_SPACE);
        driver.findElement(locator.getLocator("input___input43___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_inner")).sendKeys(val);
    }

    public String input___input43___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_inner_GetAttribute() {
        return driver.findElement(locator.getLocator("input___input43___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_inner")).getAttribute("value");
    }

    @Step("Get text of the webelement span343_Near_Miss")
    @com.epam.reportportal.annotations.Step("Get text of the webelement span343_Near_Miss")
    public String span343_Near_Miss_getText() {
        waitForElementVisible("span343_Near_Miss");
        return driver.findElement(locator.getLocator("span343_Near_Miss")).getText().trim();
    }

    @Step("Click on the webelement span343_Near_Miss")
    @com.epam.reportportal.annotations.Step("Click on the webelement span343_Near_Miss")
    public void span343_Near_Miss_Action_click() {
        DriverWait wait = new DriverWait(driver, locator);
        wait.waitUntilElementWithLocatorIsClickableWait("span343_Near_Miss", 30);
        span343_Near_Miss = driver.findElement(locator.getLocator("span343_Near_Miss"));
        clickOnElement(span343_Near_Miss);
    }

    @Step("Click on the webelement span___box45_arrow")
    @com.epam.reportportal.annotations.Step("Click on the webelement span___box45_arrow")
    public void span___box45_arrow_Action_click() {
        DriverWait wait = new DriverWait(driver, locator);
        wait.waitUntilElementWithLocatorIsClickableWait("span___box45_arrow", 30);
        span___box45_arrow = driver.findElement(locator.getLocator("span___box45_arrow"));
        clickOnElement(span___box45_arrow);
    }

    @Step("Get text of the webelement span___item112_titleText")
    @com.epam.reportportal.annotations.Step("Get text of the webelement span___item112_titleText")
    public String span___item112_titleText_getText() {
        waitForElementVisible("span___item112_titleText");
        return driver.findElement(locator.getLocator("span___item112_titleText")).getText().trim();
    }

    @Step("Click on the webelement span___item112_titleText")
    @com.epam.reportportal.annotations.Step("Click on the webelement span___item112_titleText")
    public void span___item112_titleText_Action_click() {
        DriverWait wait = new DriverWait(driver, locator);
        wait.waitUntilElementWithLocatorIsClickableWait("span___item112_titleText", 30);
        span___item112_titleText = driver.findElement(locator.getLocator("span___item112_titleText"));
        clickOnElement(span___item112_titleText);
    }

    @Step("Click on the webelement span___box46_arrow")
    @com.epam.reportportal.annotations.Step("Click on the webelement span___box46_arrow")
    public void span___box46_arrow_Action_click() {
        DriverWait wait = new DriverWait(driver, locator);
        wait.waitUntilElementWithLocatorIsClickableWait("span___box46_arrow", 30);
        span___box46_arrow = driver.findElement(locator.getLocator("span___box46_arrow"));
        clickOnElement(span___box46_arrow);
    }

    @Step("Get text of the webelement span___item122_titleText")
    @com.epam.reportportal.annotations.Step("Get text of the webelement span___item122_titleText")
    public String span___item122_titleText_getText() {
        waitForElementVisible("span___item122_titleText");
        return driver.findElement(locator.getLocator("span___item122_titleText")).getText().trim();
    }

    @Step("Click on the webelement span___item122_titleText")
    @com.epam.reportportal.annotations.Step("Click on the webelement span___item122_titleText")
    public void span___item122_titleText_Action_click() {
        DriverWait wait = new DriverWait(driver, locator);
        wait.waitUntilElementWithLocatorIsClickableWait("span___item122_titleText", 30);
        span___item122_titleText = driver.findElement(locator.getLocator("span___item122_titleText"));
        clickOnElement(span___item122_titleText);
    }

    @Step("Click on the webelement span___box47_arrow")
    @com.epam.reportportal.annotations.Step("Click on the webelement span___box47_arrow")
    public void span___box47_arrow_Action_click() {
        DriverWait wait = new DriverWait(driver, locator);
        wait.waitUntilElementWithLocatorIsClickableWait("span___box47_arrow", 30);
        span___box47_arrow = driver.findElement(locator.getLocator("span___box47_arrow"));
        clickOnElement(span___box47_arrow);
    }

    @Step("Get text of the webelement span___item132_titleText")
    @com.epam.reportportal.annotations.Step("Get text of the webelement span___item132_titleText")
    public String span___item132_titleText_getText() {
        waitForElementVisible("span___item132_titleText");
        return driver.findElement(locator.getLocator("span___item132_titleText")).getText().trim();
    }

    @Step("Click on the webelement span___item132_titleText")
    @com.epam.reportportal.annotations.Step("Click on the webelement span___item132_titleText")
    public void span___item132_titleText_Action_click() {
        DriverWait wait = new DriverWait(driver, locator);
        wait.waitUntilElementWithLocatorIsClickableWait("span___item132_titleText", 30);
        span___item132_titleText = driver.findElement(locator.getLocator("span___item132_titleText"));
        clickOnElement(span___item132_titleText);
    }

    @Step("Click on the webelement span___box48_arrow")
    @com.epam.reportportal.annotations.Step("Click on the webelement span___box48_arrow")
    public void span___box48_arrow_Action_click() {
        DriverWait wait = new DriverWait(driver, locator);
        wait.waitUntilElementWithLocatorIsClickableWait("span___box48_arrow", 30);
        span___box48_arrow = driver.findElement(locator.getLocator("span___box48_arrow"));
        clickOnElement(span___box48_arrow);
    }

    @Step("Get text of the webelement span___item141_titleText")
    @com.epam.reportportal.annotations.Step("Get text of the webelement span___item141_titleText")
    public String span___item141_titleText_getText() {
        waitForElementVisible("span___item141_titleText");
        return driver.findElement(locator.getLocator("span___item141_titleText")).getText().trim();
    }

    @Step("Click on the webelement span___item141_titleText")
    @com.epam.reportportal.annotations.Step("Click on the webelement span___item141_titleText")
    public void span___item141_titleText_Action_click() {
        DriverWait wait = new DriverWait(driver, locator);
        wait.waitUntilElementWithLocatorIsClickableWait("span___item141_titleText", 30);
        span___item141_titleText = driver.findElement(locator.getLocator("span___item141_titleText"));
        clickOnElement(span___item141_titleText);
    }

    @Step("Click on the webelement span___box49_arrow")
    @com.epam.reportportal.annotations.Step("Click on the webelement span___box49_arrow")
    public void span___box49_arrow_Action_click() {
        DriverWait wait = new DriverWait(driver, locator);
        wait.waitUntilElementWithLocatorIsClickableWait("span___box49_arrow", 30);
        span___box49_arrow = driver.findElement(locator.getLocator("span___box49_arrow"));
        clickOnElement(span___box49_arrow);
    }

    @Step("Get text of the webelement span___item163_titleText")
    @com.epam.reportportal.annotations.Step("Get text of the webelement span___item163_titleText")
    public String span___item163_titleText_getText() {
        waitForElementVisible("span___item163_titleText");
        return driver.findElement(locator.getLocator("span___item163_titleText")).getText().trim();
    }

    @Step("Click on the webelement span___item163_titleText")
    @com.epam.reportportal.annotations.Step("Click on the webelement span___item163_titleText")
    public void span___item163_titleText_Action_click() {
        DriverWait wait = new DriverWait(driver, locator);
        wait.waitUntilElementWithLocatorIsClickableWait("span___item163_titleText", 30);
        span___item163_titleText = driver.findElement(locator.getLocator("span___item163_titleText"));
        clickOnElement(span___item163_titleText);
    }

    @Step("Get text of the webelement bdi___button77_BDI_content")
    @com.epam.reportportal.annotations.Step("Get text of the webelement bdi___button77_BDI_content")
    public String bdi___button77_BDI_content_getText() {
        waitForElementVisible("bdi___button77_BDI_content");
        return driver.findElement(locator.getLocator("bdi___button77_BDI_content")).getText().trim();
    }

    @Step("Click on the webelement bdi___button77_BDI_content")
    @com.epam.reportportal.annotations.Step("Click on the webelement bdi___button77_BDI_content")
    public void bdi___button77_BDI_content_Action_click() {
        DriverWait wait = new DriverWait(driver, locator);
        wait.waitUntilElementWithLocatorIsClickableWait("bdi___button77_BDI_content", 30);
        bdi___button77_BDI_content = driver.findElement(locator.getLocator("bdi___button77_BDI_content"));
        clickOnElement(bdi___button77_BDI_content);
    }

    @Step("Get text of the webelement bdi___button450_BDI_content")
    @com.epam.reportportal.annotations.Step("Get text of the webelement bdi___button450_BDI_content")
    public String bdi___button450_BDI_content_getText() {
        waitForElementVisible("bdi___button450_BDI_content");
        return driver.findElement(locator.getLocator("bdi___button450_BDI_content")).getText().trim();
    }

    @Step("Click on the webelement bdi___button450_BDI_content")
    @com.epam.reportportal.annotations.Step("Click on the webelement bdi___button450_BDI_content")
    public void bdi___button450_BDI_content_Action_click() {
        DriverWait wait = new DriverWait(driver, locator);
        wait.waitUntilElementWithLocatorIsClickableWait("bdi___button450_BDI_content", 30);
        bdi___button450_BDI_content = driver.findElement(locator.getLocator("bdi___button450_BDI_content"));
        clickOnElement(bdi___button450_BDI_content);
    }

    @Step("Get text of the webelement span___button452_inner")
    @com.epam.reportportal.annotations.Step("Get text of the webelement span___button452_inner")
    public String span___button452_inner_getText() {
        waitForElementVisible("span___button452_inner");
        return driver.findElement(locator.getLocator("span___button452_inner")).getText().trim();
    }

    @Step("Click on the webelement span___button452_inner")
    @com.epam.reportportal.annotations.Step("Click on the webelement span___button452_inner")
    public void span___button452_inner_Action_click() {
        DriverWait wait = new DriverWait(driver, locator);
        wait.waitUntilElementWithLocatorIsClickableWait("span___button452_inner", 30);
        span___button452_inner = driver.findElement(locator.getLocator("span___button452_inner"));
        clickOnElement(span___button452_inner);
    }

    @Step("Get text of the webelement span___mbox_btn_0_inner")
    @com.epam.reportportal.annotations.Step("Get text of the webelement span___mbox_btn_0_inner")
    public String span___mbox_btn_0_inner_getText() {
        waitForElementVisible("span___mbox_btn_0_inner");
        return driver.findElement(locator.getLocator("span___mbox_btn_0_inner")).getText().trim();
    }

    @Step("Click on the webelement span___mbox_btn_0_inner")
    @com.epam.reportportal.annotations.Step("Click on the webelement span___mbox_btn_0_inner")
    public void span___mbox_btn_0_inner_Action_click() {
        DriverWait wait = new DriverWait(driver, locator);
        wait.waitUntilElementWithLocatorIsClickableWait("span___mbox_btn_0_inner", 30);
        span___mbox_btn_0_inner = driver.findElement(locator.getLocator("span___mbox_btn_0_inner"));
        clickOnElement(span___mbox_btn_0_inner);
    }
}
