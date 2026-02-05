package Opencart.Login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC_LF_010 {
	@Test
	public void ValidateLogoutTheApplicationAndBrowsingBackUsingBackButton() throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opencart.abstracta.us/");
		
		driver.findElement(By.xpath("//button[contains(text(), 'Advance')]")).click();
		driver.findElement(By.xpath("//a[@id='proceed-link']")).click();
		driver.findElement(By.xpath("//span[text()= 'My Account']")).click();
		driver.findElement(By.xpath("//a[text()= 'Login']")).click();
		
		driver.findElement(By.id("input-email")).sendKeys("sona.rani@gmail.com");
		driver.findElement(By.id("input-password")).sendKeys("sona123");
		driver.findElement(By.xpath("//input[@value='Login']")).click();
		driver.findElement(By.xpath("//span[text()= 'My Account']")).click();
		driver.findElement(By.xpath("//a[text()= 'Logout']")).click();
		
		Assert.assertTrue(driver.findElement(By.xpath("//h2[text()='My Account']")).isDisplayed());
		
		   driver.navigate().back();
		   
		Assert.assertTrue(driver.findElement(By.xpath("//a[text()='Edit Account']")).isDisplayed());
		
		 
		   Thread.sleep(3000);
		   
		driver.quit();
		
	}

}
