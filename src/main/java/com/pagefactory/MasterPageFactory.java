package com.pagefactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MasterPageFactory {
	
	
	public MasterPageFactory(WebDriver driver) {
		PageFactory.initElements(driver, this);
	
	}
	
	@FindBy(xpath ="//*[text()='Log In']")
	private WebElement LogIn_btn_homepage;
	
	
	@FindBy(xpath ="//*[@name='username']")
	private WebElement UserName;
	
	
	@FindBy(xpath ="//*[@name='password']")
	private WebElement Password;
	
	@FindBy(xpath ="//*[@name='login']")
	private WebElement Login;
	
	@FindBy(xpath="//*[text()='Create Test']")
	private WebElement CreateTest_btn;
	
	@FindBy(xpath="//*[text()='Register']")
	private WebElement Reg_btn;
	
	@FindBy(xpath="//*[@name='firstName']")
	private WebElement FirstName_btn;
	
	@FindBy(xpath="//*[@name='lastName']")
	private WebElement LastName_btn;
	
	@FindBy(xpath="//*[@name='email']")
	private WebElement Email_btn;
	
	
	@FindBy(xpath="//*[@name='user.attributes.company']")
	private WebElement Company_btn;
	
	@FindBy(xpath="//*[@value='Register']")
	private WebElement Reg_btn_Click;
	
	@FindBy(xpath="//*[text()='Invalid username or password.']")
	private WebElement InValid_btn;

	public WebElement getInValid_btn() {
		return InValid_btn;
	}

	public WebElement getReg_btn() {
		return Reg_btn;
	}

	public WebElement getFirstName_btn() {
		return FirstName_btn;
	}

	public WebElement getLastName_btn() {
		return LastName_btn;
	}

	public WebElement getEmail_btn() {
		return Email_btn;
	}

	public WebElement getCompany_btn() {
		return Company_btn;
	}

	public WebElement getReg_btn_Click() {
		return Reg_btn_Click;
	}

	public WebElement getCreateTest_btn() {
		return CreateTest_btn;
	}

	public WebElement getLogIn_btn_homepage() {
		return LogIn_btn_homepage;
	}

	public WebElement getUserName() {
		return UserName;
	}

	public WebElement getPassword() {
		return Password;
	}

	public WebElement getLogin() {
		return Login;
	}


}
