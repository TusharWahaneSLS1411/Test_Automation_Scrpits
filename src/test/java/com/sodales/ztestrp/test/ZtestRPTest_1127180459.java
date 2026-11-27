package com.sodales.ztestrp.test;
import com.sodales.testngutils.LoggerUtil;
import com.sodales.testngutils.ScreenShotUtil;
import org.openqa.selenium.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.*;
import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import java.util.concurrent.TimeUnit;
import org.testng.asserts.SoftAssert;
import java.util.Iterator;
import com.epam.healenium.SelfHealingDriver;
import com.epam.healenium.annotation.DisableHealing;
import com.sodales.webautomationexecution.DataProviderUtils;
import com.sodales.webautomationexecution.Locators;
import com.sodales.ztestrp.pages.*;
import io.qameta.allure.Allure;
import java.io.ByteArrayInputStream;
public class ZtestRPTest_1127180459 {

    Shell_Home_Sap_App_Origin_Hint shell_home_sap_app_origin_hintObj;

    Uy_S_Coigqmxarbt_Display_Sap_Ui_App_Id_Hint_E_D_E_C_A_Aa_B_D uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj;

    Shell_Home shell_homeObj;

    B_A_D_E_Dff_B_C_Ac_Login b_a_d_e_dff_b_c_ac_loginObj;

    B_A_D_E_Dff_B_C_Ac_Saml b_a_d_e_dff_b_c_ac_samlObj;

    Locators locator;

    public SelfHealingDriver driver;

    @BeforeClass
    public void configDriver() {
        WebDriverManager.chromedriver().setup();
        WebDriver selfHeal = new ChromeDriver();
        driver = SelfHealingDriver.create(selfHeal);
        driver.manage().window().maximize();
        locator = new Locators(driver, System.getProperty("user.dir") + "/src/test/resources/objectRepo/ZtestRP_MasterObjectRepo.json");
    }

    @AfterClass
    public void quitDriver() {
        ScreenShotUtil.takeScreenShot(driver, "");
        driver.quit();
    }

    @Test(dataProvider = "fileDataProvider")
    @DisableHealing()
    public void ZtestRPTest_1127180459_Test(String input_i0116_val, String input_i0118_val, String textarea___area2_inner_val, String input___input43___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_inner_val) {
       
        driver.get("https://scq-corh-0ww3ddyy.launchpad.cfapps.us10.hana.ondemand.com/site/CORH-INC-IQA#Shell-home");
        SoftAssert softAssert = new SoftAssert();
        b_a_d_e_dff_b_c_ac_samlObj = new B_A_D_E_Dff_B_C_Ac_Saml(driver, locator);
        b_a_d_e_dff_b_c_ac_samlObj.input_i0116_click();
        b_a_d_e_dff_b_c_ac_samlObj.input_i0116_sendKeys(input_i0116_val);
        /*b_a_d_e_dff_b_c_ac_samlObj.input_i0116_sendKeys(EmailAutomation.getNewEmailId("user1@sodalessolutions.com"))*/
        driver.findElement(By.id("idSIButton9")).click();
        b_a_d_e_dff_b_c_ac_samlObj.input_i0118_sendKeys(locator.decode(input_i0118_val));
        /*b_a_d_e_dff_b_c_ac_samlObj.input_i0118_sendKeys(locator.decode("cmFu=EjMzA0clxWYk92UZG9t"))*/
        b_a_d_e_dff_b_c_ac_samlObj.input_idSIButton9_click();
        b_a_d_e_dff_b_c_ac_loginObj = new B_A_D_E_Dff_B_C_Ac_Login(driver, locator);
        b_a_d_e_dff_b_c_ac_loginObj.input_idSIButton9_click();
        shell_homeObj = new Shell_Home(driver, locator);
        softAssert.assertEquals("Report Incident".trim(), shell_homeObj.span___tile15_title_inner_getText());
        shell_homeObj.span___tile15_title_inner_Action_click();
        uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj = new Uy_S_Coigqmxarbt_Display_Sap_Ui_App_Id_Hint_E_D_E_C_A_Aa_B_D(driver, locator);
        uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.span___xmlview0___id_WORKLIST_SELECT_INCIDENT_LABEL_arrow_Action_click();
        softAssert.assertEquals("Near Miss".trim(), uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.span___item5_titleText_getText());
        uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.span___item5_titleText_Action_click();
        uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.span98_sap_Action_click();
        softAssert.assertEquals(String.valueOf(java.time.LocalDate.now().getDayOfMonth()), uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.span58_13_getText());
        uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.span58_13_Action_click();
        uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.span174_sap_Action_click();
        softAssert.assertEquals("OK".trim(), uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.bdi___picker5_OK_BDI_content_getText());
        uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.bdi___picker5_OK_BDI_content_Action_click();
        uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.span___input21_vhi_Action_click();
        softAssert.assertEquals("Airport Tower #96 - RPU".trim(), uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.span___item72___clone149_titleText_getText());
        uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.span___item72___clone149_titleText_Action_click();
        uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.textarea___area2_inner_sendKeys(textarea___area2_inner_val);
        /*uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.textarea___area2_inner_sendKeys("test")*/
        uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.span___box10___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_arrow_Action_click();
        softAssert.assertEquals("Employee".trim(), uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.span___item73_titleText_getText());
        uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.span___item73_titleText_Action_click();
        uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.span___input32___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_vhi_Action_click();
        softAssert.assertEquals("Aarika Ipwell".trim(), uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.div333_Aarika_Ipwell_getText());
        uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.div333_Aarika_Ipwell_Action_click();
        uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.span___box11___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_arrow_Action_click();
        softAssert.assertEquals("Claimant".trim(), uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.span___item79_titleText_getText());
        uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.span___item79_titleText_Action_click();
        uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.input___input43___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_inner_click();
        uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.input___input43___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_inner_sendKeys(input___input43___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_inner_val);
        /*uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.input___input43___xmlview0__id_PEOPLEINVOLVED_ICON__header_0_inner_sendKeys("test")*/
        softAssert.assertEquals("Near Miss".trim(), uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.span343_Near_Miss_getText());
        uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.span343_Near_Miss_Action_click();
        uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.span___box45_arrow_Action_click();
        softAssert.assertEquals("Unsafe Act / Behavior".trim(), uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.span___item112_titleText_getText());
        uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.span___item112_titleText_Action_click();
        uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.span___box46_arrow_Action_click();
        softAssert.assertEquals("Error Likely".trim(), uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.span___item122_titleText_getText());
        uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.span___item122_titleText_Action_click();
        uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.span___box47_arrow_Action_click();
        softAssert.assertEquals("Potential First Aid".trim(), uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.span___item132_titleText_getText());
        uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.span___item132_titleText_Action_click();
        uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.span___box48_arrow_Action_click();
        softAssert.assertEquals("Electrical".trim(), uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.span___item141_titleText_getText());
        uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.span___item141_titleText_Action_click();
        uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.span___box49_arrow_Action_click();
        softAssert.assertEquals("Back Arm".trim(), uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.span___item163_titleText_getText());
        uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.span___item163_titleText_Action_click();
        softAssert.assertEquals("Submit".trim(), uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.bdi___button77_BDI_content_getText());
        uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.bdi___button77_BDI_content_Action_click();
        softAssert.assertEquals("Submit".trim(), uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.bdi___button450_BDI_content_getText());
        uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.bdi___button450_BDI_content_Action_click();
        softAssert.assertEquals("OK".trim(), uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.span___button452_inner_getText());
        uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.span___button452_inner_Action_click();
        softAssert.assertEquals("Yes".trim(), uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.span___mbox_btn_0_inner_getText());
        uy_s_coigqmxarbt_display_sap_ui_app_id_hint_e_d_e_c_a_aa_b_dObj.span___mbox_btn_0_inner_Action_click();
        shell_home_sap_app_origin_hintObj = new Shell_Home_Sap_App_Origin_Hint(driver, locator);
        shell_home_sap_app_origin_hintObj.span_userActionsMenuHeaderButton_Action_click();
        softAssert.assertEquals("Sign Out".trim(), shell_home_sap_app_origin_hintObj.div18_Sign_Out_getText());
        shell_home_sap_app_origin_hintObj.div18_Sign_Out_Action_click();
        softAssert.assertEquals("OK".trim(), shell_home_sap_app_origin_hintObj.bdi___mbox_btn_0_BDI_content_getText());
        shell_home_sap_app_origin_hintObj.bdi___mbox_btn_0_BDI_content_Action_click();
    }

    @DataProvider(name = "fileDataProvider")
    public Iterator<Object[]> ZtestRPTest_1127180459_DataProvider() {
        String filePath = System.getProperty("user.dir") + "/src/test/resources/testData/ZtestRPTest_1127180459.csv";
        Iterator<Object[]> obj = DataProviderUtils.getDataAsArray(filePath);
        return obj;
    }
}
