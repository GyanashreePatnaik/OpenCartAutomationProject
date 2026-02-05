package Opencart.register;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import Base.BaseTest;
import utils.CommonUtils;


public class TC_RF_015 extends BaseTest {
	
	WebDriver driver;
	@AfterMethod
	public void teardown( ) {
		
		driver.quit();
	}
	
	@Test
public void VerifyLeadingAndTrimingSpaceWhileRegisteringAnAccount(){
		
		
		
		
		driver.findElement(By.xpath("//span[text()='My Account']")).click();
		driver.findElement(By.xpath("//a[text()= 'Register']")).click();
		String enteredFirstname = "    Sonal   ";
		driver.findElement(By.name("firstname")).sendKeys(enteredFirstname);
		String enteredLastname = "    Nayak   ";
		driver.findElement(By.name("lastname")).sendKeys(enteredLastname);
		String enteredEmail = " "+ CommonUtils.generateBrandNewEmail()+"   ";
		driver.findElement(By.id("input-email")).sendKeys(enteredEmail);
		String enteredTelephone = "  7896547652     ";
		driver.findElement(By.name("telephone")).sendKeys(enteredTelephone);
		String enteredPassword = "  sonia@123     ";
		driver.findElement(By.name("password")).sendKeys(enteredPassword);
		String enteredConfirmPassword = "  sonia@123     ";
		driver.findElement(By.name("confirm")).sendKeys(enteredConfirmPassword);
		driver.findElement(By.xpath("//input[@type='radio' and @name='newsletter' and @value='1']")).click();
		driver.findElement(By.name("agree")).click();
		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		
		Assert.assertEquals(driver.findElement(By.name("firstname")).getAttribute("value"), enteredFirstname.trim());
		Assert.assertEquals(driver.findElement(By.name("lastname")).getAttribute("value"), enteredLastname.trim());
		Assert.assertEquals(driver.findElement(By.id("input-email")).getAttribute("value"), enteredEmail.trim());
		Assert.assertEquals(driver.findElement(By.name("telephone")).getAttribute("value"), enteredTelephone.trim());
		Assert.assertEquals(driver.findElement(By.name("password")).getAttribute("value"), enteredPassword.trim());
		Assert.assertEquals(driver.findElement(By.name("confirm")).getAttribute("value"), enteredConfirmPassword.trim());
		

		
	}
		

}
