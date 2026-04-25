package com.saucedemo.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.saucedemo.base.BaseClass;

public class InventoryPage extends BaseClass{
	public InventoryPage()
	{
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="add-to-cart-sauce-labs-backpack")
	private WebElement backPackAddToCart;
	@FindBy(id="add-to-cart-sauce-labs-bolt-t-shirt")
	private WebElement tShirtAddToCart;
	@FindBy(id="add-to-cart-sauce-labs-fleece-jacket")
	private WebElement fleeceJacketAddToCart;
	public WebElement getBackPackAddToCart() {
		return backPackAddToCart;
	}
	public WebElement gettShirtAddToCart() {
		return tShirtAddToCart;
	}
	public WebElement getFleeceJacketAddToCart() {
		return fleeceJacketAddToCart;
	}
	
}
