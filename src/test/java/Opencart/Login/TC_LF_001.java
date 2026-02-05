package Opencart.Login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC_LF_001 {
	@Test
	public void VerifytheLoginPageWithValidCredentials() {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opencart.abstracta.us/");
		driver.findElement(By.xpath("//button[contains(text(), 'Advance')]")).click();
		driver.findElement(By.xpath("//a[@id='proceed-link']")).click();
		driver.findElement(By.xpath("//span[text()= 'My Account']")).click();
		driver.findElement(By.xpath("//a[text()= 'Login']")).click();
	
		driver.findElement(By.id("input-email")).sendKeys("neha13@gmail.com");
		driver.findElement(By.id("input-password")).sendKeys("neha12345");
		driver.findElement(By.xpath("//input[@value='Login']")).click();
	
		Assert.assertTrue(driver.findElement(By.xpath("//h2[text()='My Account']")).isDisplayed());
		driver.quit();
	}
	
	

}
