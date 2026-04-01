package tests;

import org.testng.annotations.*;
import org.testng.Assert;
import base.BaseTest;
import pages.LoginPage;
import utilities.ExcelUtils;

public class LoginTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] getData() {
        return ExcelUtils.getData("src/test/resources/TestData/LoginData.xlsx", "Sheet1");
    }

    @Test(dataProvider = "loginData")
    public void verifyLogin(String user, String pass) {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(user, pass);

        if(user.equals("standard_user")) {
            Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
        } else {
            Assert.assertTrue(driver.getPageSource().contains("Epic sadface"));
        }
    }
}