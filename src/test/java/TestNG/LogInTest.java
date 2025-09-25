package TestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.pagefactory.MasterPageFactory;

public class LogInTest {
	MasterPageFactory mpf;
	@Test
	public void getLogin() {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://www.blazemeter.com/");
		mpf = new MasterPageFactory(driver);
		mpf.getLogIn_btn_homepage().click();
		mpf.getUserName().sendKeys("taswas21@gmail.com");
		mpf.getPassword().sendKeys("Tasmim1$");
		mpf.getLogin().click();
	
		
	}

}
