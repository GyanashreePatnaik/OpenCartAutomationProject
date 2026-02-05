package Opencart.register;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;
import org.openqa.selenium.By;

public class TC_RF_003 extends BaseTest{
	
	@Test
	public void RegisterWithoutFillFields() {
		
	
	
	driver.findElement(By.xpath("//span[text()='My Account']")).click();
	driver.findElement(By.xpath("//a[text()='Register']")).click();
	driver.findElement(By.xpath("//input[@value='Continue']")).click();
	
	String expectedwarningforfirstname = "First Name must be between 1 and 32 characters!";
	String expectedwarningforlastname = "Last Name must be between 1 and 32 characters!";
	String expectedwarningforemail = "E-Mail Address does not appear to be valid!";
	String expectedwarningforTelephone = "Telephone must be between 3 and 32 characters!";
	String expectedwarningforPassword = "Password must be between 4 and 20 characters!";
	String expectedwarningforPrivacypolicy = "Warning: You must agree to the Privacy Policy!";
	
	Assert.assertEquals(driver.findElement(By.xpath("//input[@name= 'firstname']/following-sibling::div")).getText(), expectedwarningforfirstname);
	Assert.assertEquals(driver.findElement(By.xpath("//input[@name= 'lastname']/following-sibling::div")).getText(), expectedwarningforlastname);
	Assert.assertEquals(driver.findElement(By.xpath("//input[@name= 'email']/following-sibling::div")).getText(), expectedwarningforemail);
	Assert.assertEquals(driver.findElement(By.xpath("//input[@name= 'telephone']/following-sibling::div")).getText(), expectedwarningforTelephone);
	Assert.assertEquals(driver.findElement(By.xpath("//input[@name= 'password']/following-sibling::div")).getText(), expectedwarningforPassword);
	Assert.assertEquals(driver.findElement(By.xpath("//div[@class= 'alert alert-danger alert-dismissible']")).getText(), expectedwarningforPrivacypolicy);
	
	driver.quit();

	}

}
