package Opencart.Login;

import java.io.File;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;
import utils.CommonUtils;

public class TC_LF_017 extends BaseTest{
	@Test
	public void VerifytheUIOfTheLoginPage() throws Throwable {
		
		driver.findElement(By.xpath("//span[text()='My Account']")).click();
	    driver.findElement(By.xpath("//a[text()='Login']")).click();
	    
	    TakesScreenshot ts = (TakesScreenshot)driver;
	    File srcScreenshot = ts.getScreenshotAs(OutputType.FILE);
	    
	    FileHandler.copy(srcScreenshot, new File(System.getProperty("user.dir")+"\\Screenshot\\actualLoginPageUI.png")); 
		
	    Assert.assertTrue(CommonUtils.compareTwoScreenshots(System.getProperty("user.dir")+"\\Screenshot\\expectedLoginPageUI.png", System.getProperty("user.dir")+"\\Screenshot\\actualLoginPageUI.png")); 
		
	    
	}

}
