package com.saucedemo.pages;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.saucedemo.base.BaseClass;

public class CartPage extends BaseClass{
	public CartPage()
	{
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//a[@class='shopping_cart_link']")
	private WebElement cartBadge;
	@FindBy(className = "inventory_item_name")
	private List<WebElement> productNames;
	@FindBy(id="remove-sauce-labs-backpack")
	private WebElement removeButton;
	@FindBy(id="continue-shopping")
	private WebElement continueShopping;
	@FindBy(id="checkout")
	private WebElement checkOut;
	public WebElement getCartBadge() {
		return cartBadge;
	}
	
	public List<WebElement> getProductNames() {
		return productNames;
	}

	public WebElement getRemoveButton() {
		return removeButton;
	}
	public WebElement getContinueShopping() {
		return continueShopping;
	}
	public WebElement getCheckOut() {
		return checkOut;
	}
	
}
