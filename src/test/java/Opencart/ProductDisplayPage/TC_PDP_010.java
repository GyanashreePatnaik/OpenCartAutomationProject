package Opencart.ProductDisplayPage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_PDP_010 extends BaseTest{
	
	@BeforeMethod
	public void ProductDisplayPage () {
		
		driver.findElement(By.name("search")).sendKeys("Apple Cinema 30\"");
		driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();
		driver.findElement(By.xpath("//a[text()='Apple Cinema 30\"']")).click();
	}

	@Test
	public void ValidateAllTheFieldsInTheReviewTabAreMandatoryFields () {
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Reviews (0)']"))).click();
		
		driver.findElement(By.xpath("//button[text()='Continue']")).click();
		
		Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'alert-danger') and contains(text(),'Please select a review rating')]"))).isDisplayed());
		
		
	}
}
