package Opencart.ProductCompare;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_PC_005 extends BaseTest{
	
	@Test
	public void ValidateAddingTheProductForComparisionFromGridViewOfProductCategoryOrSubCategorypage () {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		Actions action = new Actions(driver);
		
		WebElement DesktopMenu = driver.findElement(By.xpath("//a[text()='Desktops']"));
		action.moveToElement(DesktopMenu).perform();
		
		driver.findElement(By.xpath("//a[text()='Show All Desktops']")).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[text()='Desktops']"))).isDisplayed();
		
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='grid-view']"))).click();
		
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Canon EOS 5D']"))).click();
		driver.findElement(By.xpath("//i[@class='fa fa-exchange']")).click();
		
		Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='alert alert-success alert-dismissible']"))).isDisplayed());


		
		
		
		
}
	
}