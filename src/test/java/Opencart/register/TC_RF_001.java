package Opencart.register;

import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_RF_001 extends BaseTest {
	
 
	@Test
	public void  registerWithManditoryFields(){
		// TODO Auto-generated method stub

		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//span[text()= 'My Account']")).click();
		driver.findElement(By.xpath("//a[text()= 'Register']")).click();
		driver.findElement(By.name("firstname")).sendKeys("Sonali");
		driver.findElement(By.name("lastname")).sendKeys("Sharma");
		driver.findElement(By.id("input-email")).sendKeys(generateNewEmail());
		driver.findElement(By.name("telephone")).sendKeys("9876545623");
		driver.findElement(By.name("password")).sendKeys("sonali*12345");
		driver.findElement(By.name("confirm")).sendKeys("sonali*12345");
		driver.findElement(By.name("agree")).click();
		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(
			    By.xpath("//h1[text()='Account']")));
		
		String expectedheading = "Account";
		String actualheading = driver.findElement(
		    By.xpath("//h1[text()='Account']")).getText();
		Assert.assertEquals(actualheading, expectedheading);
		
		driver.findElement(By.xpath("//a[text()= 'Continue']")).click();
		driver.quit();
		
		
		
			
	}

	
	public String generateNewEmail() {
		
		return new Date().toString().replaceAll("\\s", "").replaceAll("\\:", "") + "@gmail.com";
	}
}