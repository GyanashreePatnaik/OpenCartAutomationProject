package Opencart.Login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC_LF_008 {

	@Test
	public  void VerifyPlaceHolderTextFieldInLoginPage(){
		
	WebDriverManager.chromedriver().setup();
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://opencart.abstracta.us/");
	driver.findElement(By.xpath("//button[contains(text(), 'Advance')]")).click();
	driver.findElement(By.xpath("//a[@id='proceed-link']")).click();
	driver.findElement(By.xpath("//span[text()= 'My Account']")).click();
	driver.findElement(By.xpath("//a[text()= 'Login']")).click();
	
	String emailPlaceHolderText="E-Mail Address";
	Assert.assertEquals(driver.findElement(By.id("input-email")), emailPlaceHolderText);
	
	String passwordPlaceHolderText="Password";
	Assert.assertEquals(driver.findElement(By.id("input-password")), passwordPlaceHolderText);
	
	driver.quit();
	
	
	}
}
