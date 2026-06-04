package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {
	@FindBy(className="ico-login")
	public WebElement login_link;
	
	@FindBy(id="Email")
	public WebElement email;
	
	@FindBy(id="password")
	public WebElement password;
	
	@FindBy(css=".button-1.login-button")
	public WebElement login_button;
	
	@FindBy(xpath="//a[contains(text(),'books')]")
	public WebElement books;
	   public Homepage(WebDriver driver) {
		   PageFactory.initElements(driver, this);
	   }
	
	}
