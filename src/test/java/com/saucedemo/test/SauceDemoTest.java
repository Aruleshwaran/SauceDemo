package com.saucedemo.test;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.saucedemo.base.BaseClass;
import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.CheckOutPage;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;

public class SauceDemoTest extends BaseClass{
	@BeforeClass
	public void beforeClass() {
		launchBrowser();
		launchUrl("https://www.saucedemo.com/");
		maximizeWindow();
	}
	@Parameters({"username","password"})
	@Test
	public void allLogin(String userName,String passWord)  {
		LoginPage lp = new LoginPage();
		WebElement textUserName = lp.getTextUserName();
		insertText(textUserName, userName);
		insertText(lp.getTextPassWord(),passWord);
		buttonClick(lp.getLoginButton());
		//Inventory Page
		Assert.assertTrue(getPageUrl().contains("inventory"),"Verify Inventory Page");
		InventoryPage ip = new InventoryPage();
		WebElement backPack = ip.getBackPackAddToCart();
		buttonClick(backPack);
		buttonClick(ip.gettShirtAddToCart());
		buttonClick(ip.getFleeceJacketAddToCart());
		//Cart Page
		CartPage cp = new CartPage();
		buttonClick(cp.getCartBadge());
		Assert.assertTrue(getPageUrl().contains("cart"),"Verify Cart Page");
		List<WebElement> productNames = cp.getProductNames();
		for (int i = 0; i < productNames.size(); i++) {
			WebElement products = productNames.get(i);
			System.out.println(getTextFromPage(products));
		}
		buttonClick(cp.getCheckOut());
		//CheckOut Page
		CheckOutPage check = new CheckOutPage();
		Assert.assertTrue(getPageUrl().contains("checkout-step"), "Verify Checkout Page");
		insertText(check.getFirstName(), "Aruleshwaran");
		insertText(check.getLastName(), "NS");
		insertText(check.getPostalCode(), "123556");
		Assert.assertEquals(getAttributeValue(check.getPostalCode()), "123556", "Verify Postal Code");
		buttonClick(check.getContinueButton());
		buttonClick(check.getFinishButton());
		System.out.println(getTextFromPage(check.getOrderText()));
	}
}
