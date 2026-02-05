package Opencart.register; 
import java.io.File; import java.io.IOException; 
import org.openqa.selenium.By; 
import org.openqa.selenium.OutputType; 
import org.openqa.selenium.TakesScreenshot; 
import org.openqa.selenium.io.FileHandler; 
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;
import utils.CommonUtils; 



public class TC_RF_020 extends BaseTest{ 
	
	@Test 
	public void VerifytheUIOfTheRegisterAccountPage() throws IOException { 
	
    driver.findElement(By.xpath("//span[text()='My Account']")).click(); 
	driver.findElement(By.xpath("//a[text()='Register']")).click(); 
	
	TakesScreenshot ts = (TakesScreenshot)driver; 
	File srcScreenshot = ts.getScreenshotAs(OutputType.FILE); 
	FileHandler.copy(srcScreenshot, new File(System.getProperty("user.dir")+"\\Screenshot\\actualRegisterPageUI.png")); 
	
	Assert.assertTrue(CommonUtils.compareTwoScreenshots(System.getProperty("user.dir")+"\\Screenshot\\expectedRegisterPageUI.png", System.getProperty("user.dir")+"\\Screenshot\\actualRegisterPageUI.png")); 
	
	driver.quit();
} 
 }

