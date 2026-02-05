package Opencart.Login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC_LF_006 {
	@Test
	public void VerifyForgottenPasswordLinkavaibleInLoginPageIsWorking() {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opencart.abstracta.us/");
		driver.findElement(By.xpath("//button[contains(text(), 'Advance')]")).click();
		driver.findElement(By.xpath("//a[@id='proceed-link']")).click();
		driver.findElement(By.xpath("//span[text()= 'My Account']")).click();
		driver.findElement(By.xpath("//a[text()= 'Login']")).click();
		
		driver.findElement(By.xpath("//a[contains(text(),'Forgotten')]")).click();
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys("nisha13@gmail.com");
		driver.findElement(By.xpath("//input[@class='btn btn-primary']")).click();
		
		String expectedSuccessMsg = "An email with a confirmation link has been sent your email address.";
		String actualSuccessMsg = driver.findElement(By.xpath("//div[@class='alert alert-success alert-dismissible']")).getText();
		
		Assert.assertEquals(expectedSuccessMsg , actualSuccessMsg);
		driver.quit();
		
		
		
	}
	

}
