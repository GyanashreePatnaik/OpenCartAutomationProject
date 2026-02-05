package Opencart.register;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Base.BaseTest;
import utils.CommonUtils;


public class TC_RF_014 extends BaseTest{
	
	WebDriver driver;
	@AfterMethod
	public void teardown () {
		
		driver.quit();
		
	}
	
	@Test(dataProvider= "passwordSuplier" )
	public void VerifyRegisteringAnAccountByfollowingPasswordComplexityStandard(String PasswordText ) {

		driver.findElement(By.xpath("//span[text()='My Account']")).click();
		driver.findElement(By.xpath("//a[text()= 'Register']")).click();
		driver.findElement(By.name("firstname")).sendKeys("Sonal");
		driver.findElement(By.name("lastname")).sendKeys("Nayak");
		driver.findElement(By.id("input-email")).sendKeys(CommonUtils.generateBrandNewEmail());
		driver.findElement(By.name("telephone")).sendKeys("7896547652");
		driver.findElement(By.name("password")).sendKeys(PasswordText);
		driver.findElement(By.name("confirm")).sendKeys(PasswordText);
		driver.findElement(By.xpath("//input[@type='radio' and @name='newsletter' and @value='1']")).click();
		driver.findElement(By.name("agree")).click();
		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		
		String expectedWarninginPasswordField = "Password entered is not matching the Complexity standard";
		Assert.assertEquals(driver.findElement(By.xpath("//input[@name ='password']/following-sibling::div")).getText(), expectedWarninginPasswordField);
		Assert.assertFalse(driver.findElement(By.xpath("//p[text()='Congratulations! Your new account has been successfully created!]'")).isDisplayed());
	}

	@DataProvider (name = "passwordSuplier")
	public Object[] [] supplyPassword() { 
	Object[] [] data = {{"123"} ,{"8ert"} ,{"fghy"} ,{"*&^%"} ,{"@edc"}};
	  return data;
	
		
	}
}

