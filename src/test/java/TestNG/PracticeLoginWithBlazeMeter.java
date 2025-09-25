package TestNG;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PracticeLoginWithBlazeMeter {
	@Test
	public void getLogin() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://auth.blazemeter.com/auth/realms/blazect/protocol/saml/clients/blazemeter");
		driver.findElement(By.xpath("//*[@name='username']")).sendKeys("taswas21@gmail.com");
		driver.findElement(By.xpath("//*[@name='password']")).sendKeys("Tasmim1$");
		driver.findElement(By.xpath("//*[@name='login']")).click();
		
		
		
		driver.quit();
		}

}
