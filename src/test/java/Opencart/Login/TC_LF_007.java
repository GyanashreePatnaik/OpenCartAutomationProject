package Opencart.Login;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC_LF_007 {
	@Test
	public void VerifyLoginPageByEnteringKeyboardKeys() throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opencart.abstracta.us/");
		driver.findElement(By.xpath("//button[contains(text(), 'Advance')]")).click();
		driver.findElement(By.xpath("//a[@id='proceed-link']")).click();
		driver.findElement(By.xpath("//span[text()= 'My Account']")).click();
		driver.findElement(By.xpath("//a[text()= 'Login']")).click();
		
		Actions actions = new Actions(driver);
		
		for (int i=1 ; i<=23 ; i++) {
		actions.sendKeys(Keys.TAB).perform();
				
		}
				
		actions.sendKeys("nisha13@gmail.com").pause(Duration.ofSeconds(1))
	    .sendKeys(Keys.TAB).pause(Duration.ofSeconds(1)).sendKeys("123456")
	    .pause(Duration.ofSeconds(1)).sendKeys(Keys.TAB).pause(Duration.ofSeconds(1))
	    .sendKeys(Keys.TAB).pause(Duration.ofSeconds(1))
	    .sendKeys(Keys.ENTER).build().perform();
		
		   Thread.sleep(3000);
		
		Assert.assertTrue(driver.findElement(By.xpath("//h2[contains(text(), 'My Account')]")).isDisplayed());
		
		driver.quit();
		
	}
}
