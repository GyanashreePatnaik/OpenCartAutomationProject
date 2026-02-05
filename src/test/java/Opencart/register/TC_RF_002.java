package Opencart.register;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Date;
import Base.BaseTest;
import org.openqa.selenium.By;

public class TC_RF_002 extends BaseTest{
	
	

	@Test
	public void RegisterWillAlltheFields() {
		
		driver.findElement(By.xpath("//span[text()='My Account']")).click();
		driver.findElement(By.xpath("//a[text()= 'Register']")).click();
		driver.findElement(By.name("firstname")).sendKeys("Sonal");
		driver.findElement(By.name("lastname")).sendKeys("Nayak");
		driver.findElement(By.id("input-email")).sendKeys(generateNewEmail());
		driver.findElement(By.name("telephone")).sendKeys("7896547652");
		driver.findElement(By.name("password")).sendKeys("sonal*098");
		driver.findElement(By.name("confirm")).sendKeys("sonal*098");
		driver.findElement(By.xpath("//input[@type='radio' and @name='newsletter' and @value='0']")).click();
		driver.findElement(By.name("agree")).click();
		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		
		// Wait for 1 second
		try {
		    // Wait for 1 second
		    Thread.sleep(1000);
		} catch (InterruptedException e) {
		    e.printStackTrace();
		}

		Assert.assertTrue(driver.findElement(By.xpath("//a[@class='list-group-item' and text()='Logout']")).isDisplayed());
		String expectedheading = "Account";
		Assert.assertEquals(driver.findElement(By.xpath("//h1[text()='Account']")).getText(), expectedheading);
		driver.findElement(By.xpath("//a[text()='Continue']")).click();
		driver.quit();
		
	}

     public String generateNewEmail() {
		
		return new Date().toString().replaceAll("\\s", "").replaceAll("\\:", "") + "@gmail.com";
	}
	
	}