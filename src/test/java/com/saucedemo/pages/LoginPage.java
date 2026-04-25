package com.saucedemo.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.saucedemo.base.BaseClass;

public class LoginPage extends BaseClass{
	public LoginPage()
	{
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="user-name")
	private WebElement textUserName;
	@FindBy(id="password")
	private WebElement textPassWord;
	@FindBy(id="login-button")
	private WebElement loginButton;
	@FindBy(xpath="//h3[contains(text(),'Epic sadface')]")
	private WebElement errorMessage;
	
	public WebElement getTextUserName() {
		return textUserName;
	}
	public WebElement getTextPassWord() {
		return textPassWord;
	}
	public WebElement getLoginButton() {
		return loginButton;
	}
	public WebElement getErrorMessage() {
		return errorMessage;
	}
	
}
