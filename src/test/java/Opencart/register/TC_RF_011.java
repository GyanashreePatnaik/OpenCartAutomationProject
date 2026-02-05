package Opencart.register;


import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;
import utils.CommonUtils;

public class TC_RF_011 extends BaseTest{
	
	@Test
	public void VerfyRegisteringAnAccountByEnteringKeyboardKeys() throws InterruptedException {
	
	
	
	driver.findElement(By.xpath("//span[text()='My Account']")).click();
    driver.findElement(By.xpath("//a[text()='Register']")).click();
    
    Actions actions = new Actions(driver);
    
    for (int i=1; i<=23; i++) {
    
    actions.sendKeys(Keys.TAB).perform();
    }
    
    actions.sendKeys("Manisha").pause(Duration.ofSeconds(1))
    .sendKeys(Keys.TAB).pause(Duration.ofSeconds(1)).sendKeys("Gupta")
    .sendKeys(Keys.TAB).pause(Duration.ofSeconds(1)).sendKeys(CommonUtils.generateBrandNewEmail())
    .sendKeys(Keys.TAB).pause(Duration.ofSeconds(1)).sendKeys("78965474567")
    .sendKeys(Keys.TAB).pause(Duration.ofSeconds(1)).sendKeys("Mani*12345")
    .sendKeys(Keys.TAB).pause(Duration.ofSeconds(1)).sendKeys("Mani*12345")
    .sendKeys(Keys.TAB).pause(Duration.ofSeconds(1)).sendKeys(Keys.ARROW_LEFT)
    .pause(Duration.ofSeconds(1)).sendKeys(Keys.TAB).pause(Duration.ofSeconds(1))
    .sendKeys(Keys.TAB).pause(Duration.ofSeconds(1)).sendKeys(Keys.SPACE)
    .pause(Duration.ofSeconds(1)).sendKeys(Keys.TAB).pause(Duration.ofSeconds(1))
    .sendKeys(Keys.ENTER).build().perform();
    
    Thread.sleep(3000);
    
  
 Assert.assertTrue(driver.findElement(By.xpath("//*[@id='column-right']//a[text()='Logout']")).isDisplayed());
 Assert.assertTrue(driver.findElement(By.xpath("//p[text()='Congratulations! Your new account has been successfully created!']")).isDisplayed());
    
 driver.quit();

	}
}
