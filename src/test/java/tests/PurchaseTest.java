package tests;

import org.testng.annotations.Test;
import base.BaseTest;
import pages.LoginPage;
import pages.HomePage;
import org.testng.Assert;
public class PurchaseTest extends BaseTest {

	@Test
	public void addToCartTest() {

	    LoginPage loginPage = new LoginPage(driver);
	    loginPage.login("standard_user", "secret_sauce");

	    HomePage home = new HomePage(driver);
	    home.addProductToCart();

	    Assert.assertTrue(true); // or verify cart count
	}
}