package com.saucedemo.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.saucedemo.base.BaseClass;

public class CheckOutPage extends BaseClass{
	public CheckOutPage()
	{
		PageFactory.initElements(driver, this);
	}
	@FindBy(id ="first-name")
	private WebElement firstName;
	@FindBy(id ="last-name")
	private WebElement lastName;
	@FindBy(id ="postal-code")
	private WebElement postalCode;
	@FindBy(id="continue")
	private WebElement continueButton;
	@FindBy(xpath ="//button[text()='Finish']")
	private WebElement finishButton;
	@FindBy(xpath = "//h2[contains(text(),'Thank you')]")
	private WebElement orderText;
	public  WebElement getFirstName() {
		return firstName;
	}
	public WebElement getLastName() {
		return lastName;
	}
	public WebElement getPostalCode() {
		return postalCode;
	}
	public WebElement getContinueButton() {
		return continueButton;
	}
	public WebElement getFinishButton() {
		return finishButton;
	}
	public WebElement getOrderText() {
		return orderText;
	}
	
		
}
