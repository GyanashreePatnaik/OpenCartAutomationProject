package Opencart.HeaderMenuFooteOptions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_HMF_011 extends BaseTest{
	
	@Test
	public void ValidateThePageURLPageHeadingAndPageTitleOfAllTheFooterOptionpages () {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));
		driver.findElement(By.xpath("//footer//div//ul[@class='list-unstyled']//a[text()='About Us']")).click();
		
		String expectedHeading ="About Us";
		Assert.assertEquals(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[text()='About Us']"))).getText(), expectedHeading);
		
		String expectedTitle ="About Us";
		Assert.assertEquals(driver.getTitle(), expectedTitle);
		
		String expectedUrl ="https://opencart.abstracta.us/index.php?route=information/information&information_id=4";
		Assert.assertEquals(driver.getCurrentUrl(), expectedUrl);
		
		driver.findElement(By.xpath("//footer//div//ul[@class='list-unstyled']//a[text()='Delivery Information']")).click();
		String expectedheading ="Delivery Information";
		Assert.assertEquals(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[text()='Delivery Information']"))).getText(), expectedheading);
		
		String expectedtitle ="Delivery Information";
		Assert.assertEquals(driver.getTitle(), expectedtitle);
		
		String expectedurl ="https://opencart.abstracta.us/index.php?route=information/information&information_id=6";
		Assert.assertEquals(driver.getCurrentUrl(), expectedurl);
		
		driver.findElement(By.xpath("//footer//div//ul[@class='list-unstyled']//a[text()='Privacy Policy']")).click();
		String expecteddheading ="Privacy Policy";
		Assert.assertEquals(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[text()='Privacy Policy']"))).getText(), expecteddheading);
		
		String expecteddtitle ="Privacy Policy";
		Assert.assertEquals(driver.getTitle(), expecteddtitle);
		
		String expecteddurl ="https://opencart.abstracta.us/index.php?route=information/information&information_id=3";
		Assert.assertEquals(driver.getCurrentUrl(), expecteddurl);
		
		driver.findElement(By.xpath("//footer//div//ul[@class='list-unstyled']//a[text()='Terms & Conditions']")).click();
		String expectedHEADING ="Terms & Conditions";
		Assert.assertEquals(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[text()='Terms & Conditions']"))).getText(), expectedHEADING);
		
		String expectedTITLE ="Terms & Conditions";
		Assert.assertEquals(driver.getTitle(), expectedTITLE);
		
		String expecteddURL ="https://opencart.abstracta.us/index.php?route=information/information&information_id=5";
		Assert.assertEquals(driver.getCurrentUrl(), expecteddURL);
		
		
		
	}

}
