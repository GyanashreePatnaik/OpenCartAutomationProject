package Opencart.ProductDisplayPage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_PDP_009 extends BaseTest{
	
	@BeforeMethod
	public void ProductDisplayPage () {
		
		driver.findElement(By.name("search")).sendKeys("Apple Cinema 30\"");
		driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();
		driver.findElement(By.xpath("//a[text()='Apple Cinema 30\"']")).click();
	}
	
	@Test
	public void ValidateTheUserIsAbleToWriteAReviewForTheProductFromTheReviewsTabOfProductDisplayPage () {
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Reviews (0)']"))).click();
		driver.findElement(By.name("name")).sendKeys("Radhika");
		driver.findElement(By.id("input-review")).sendKeys("Loved this Product:)");
		driver.findElement(By.xpath("//input[@name='rating' and @value='4']")).click();
		driver.findElement(By.xpath("//button[text()='Continue']")).click();
		
		
		
		
	}

}
