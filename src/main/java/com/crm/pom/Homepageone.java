package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepageone {
	@FindBy(className="ico-login")
	private WebElement login_link;
	
	@FindBy(id="Email")
	private WebElement email;
	
	@FindBy(id="password")
	private  WebElement password;
	
	@FindBy(css=".button-1.login-button")
	private WebElement login_button;
	
	@FindBy(xpath="//*[contains(text(),'Books')]")
	private  WebElement books;
	   public Homepageone(WebDriver driver) {
		   PageFactory.initElements(driver, this);
	   }
	  
	   public  WebElement loginlink() {
		// TODO Auto-generated method stub
		return login_link ;
	   }
	   public WebElement getEmail() {
		   return email;
	   }
	   public WebElement getpassword() {
		   return password;
	   }
	   public WebElement getlogin(){
		   return login_button;
	   }
	   public WebElement getbook() {
		   return books;
	   }
		   


}
