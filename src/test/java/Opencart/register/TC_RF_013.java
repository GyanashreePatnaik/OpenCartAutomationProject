package Opencart.register;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_RF_013 extends BaseTest {
	@Test
	public void verifyRegisteringAccountByOnlySpace() {
		
		driver.findElement(By.xpath("//span[text()='My Account']")).click();
	    driver.findElement(By.xpath("//a[text()='Register']")).click();
	    
	   driver.findElement(By.id("input-firstname")).sendKeys(" ");
	   driver.findElement(By.id("input-lastname")).sendKeys(" ");
	   driver.findElement(By.id("input-email")).sendKeys(" ");
	   driver.findElement(By.name("telephone")).sendKeys(" ");
	   driver.findElement(By.name("password")).sendKeys(" ");
	   driver.findElement(By.name("confirm")).sendKeys(" ");
	   driver.findElement(By.xpath("//input[@type='radio' and @name='newsletter' and @value='1']")).click();
	   driver.findElement(By.name("agree")).click();
	   driver.findElement(By.xpath("//input[@value='Continue']")).click();
	   
	   String expectedWarningForFirstnameField = "First Name must be between 1 and 32 characters!";
	   Assert.assertEquals(driver.findElement(By.xpath("//input[@id ='input-firstname']/following-sibling::div")).getText(), expectedWarningForFirstnameField);
	   
	   String expectedWarningForLastnameField = "Last Name must be between 1 and 32 characters!";
	   Assert.assertEquals(driver.findElement(By.xpath("//input[@id ='input-lastname']/following-sibling::div")).getText(), expectedWarningForLastnameField);
	   
	   String expectedWarningForEmailField = "E-Mail Address does not appear to be valid!";
	   Assert.assertEquals(driver.findElement(By.xpath("//input[@id ='input-email']/following-sibling::div")).getText(), expectedWarningForEmailField);
	   
	   String expectedWarningForTelephoneField = "Telephone must be between 3 and 32 characters!";
	   Assert.assertEquals(driver.findElement(By.xpath("//input[@name ='telephone']/following-sibling::div")).getText(), expectedWarningForTelephoneField);
	   
	   String expectedWarningForPasswordField = "Password must be between 4 and 20 characters!";
	   Assert.assertEquals(driver.findElement(By.xpath("//input[@name ='password']/following-sibling::div")).getText(), expectedWarningForPasswordField);
	   
	   driver.quit();
	  
		
	    
	}

}
