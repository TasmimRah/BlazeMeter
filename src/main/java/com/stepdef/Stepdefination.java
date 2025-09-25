package com.stepdef;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import com.pagefactory.MasterPageFactory;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Stepdefination {
	WebDriver driver;
	MasterPageFactory mpf;
	@Given("Open the browser")
	public void open_the_browser() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}

	@Given("pass the URL {string}")
	public void pass_the_url(String URL) {
		  mpf = new MasterPageFactory(driver);
	    driver.navigate().to(URL);
	 
	}

	@Given("click on login button in homepage")
	public void click_on_login_button_in_homepage() {
	    mpf.getLogIn_btn_homepage().click();
	}

	@When("Click on Register button in homepage")
	public void click_on_register_button_in_homepage() {
	    //Actions ac = new Actions(driver);
	    //ac.moveToElement(mpf.getReg_btn()).perform();
		mpf.getReg_btn().click();
	}

	@When("Enter First Name in the First Name field {string}")
	public void enter_first_name_in_the_first_name_field( String FirstName) {
	   mpf.getFirstName_btn().sendKeys(FirstName);
	}

	@When("Enter Last Name in the Last Name field {string}")
	public void enter_last_name_in_the_last_name_field(String LastName) {
	    mpf.getLastName_btn().sendKeys(LastName);
	}

	@When("Enter Email in the Email field {string}")
	public void enter_email(String Email) {
		mpf.getEmail_btn().sendKeys(Email);
	}

	@When("Enter Company name in the Company field {string}")
	public void enter_company_name_in_the_company_field(String Company) {
		mpf.getCompany_btn().sendKeys(Company);
	}

	@When("Click on Register button")
	public void click_on_register_button() {
	    mpf.getReg_btn_Click().click();
	}

	@Then("Validate that Register  is successful")
	public void validate_that_register_is_successful() {
	    System.out.println("Successful"); 
	}
	@When("Enter email in the email field {string}")
	public void enter_email_in_the_email_field(String Email ) {
		mpf.getUserName().sendKeys(Email);
	   
	}

	@When("Enter password in the password field {string}")
	public void enter_password_in_the_password_field(String Password) {
	   mpf.getPassword().sendKeys(Password);
	}

	@When("click on login button")
	public void click_on_login_button() {
     mpf.getLogin().click();
	}

	@Then("Validate that login  is successful")
	public void validate_that_login_is_successful() {
		System.out.println("Successful");
	}


	@Then("Validate that login  is not successful")
	public void validate_that_login_is_not_successful() {
		//Assert.assertTrue(mpf.getInValid_btn().isDisplayed(), "Login failed");
		System.out.println("Not Successful");
		}




	
	
	
}