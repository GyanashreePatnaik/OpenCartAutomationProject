package Opencart.HomePage;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_HP_006 extends BaseTest{
	
	@BeforeMethod
    public void LoginToApplication() {

        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.xpath("//a[text()='Login']")).click();

        driver.findElement(By.id("input-email")).sendKeys("sona.rani@gmail.com");
        driver.findElement(By.id("input-password")).sendKeys("sona123");
        driver.findElement(By.xpath("//input[@value='Login']")).click();
    }
	
	@Test
	public void ValidateNavigatingToHomePageUsingHomeIconOptionOfTheBreadcrumbInDifferentPagesOfTheApplication () {
		
		driver.findElement(By.xpath("//i[@class='fa fa-home']")).click();
		Assert.assertTrue(driver.findElement(By.xpath("//div[@id='slideshow0']//div[contains(@class,'swiper-slide-active')]//img")).isDisplayed());
		
		driver.findElement(By.xpath("//a[text()='Desktops']")).click();
		driver.findElement(By.xpath("//a[text()='Show All Desktops']")).click();
		driver.findElement(By.xpath("//i[@class='fa fa-home']")).click();
		Assert.assertTrue(driver.findElement(By.xpath("//div[@id='slideshow0']//div[contains(@class,'swiper-slide-active')]//img")).isDisplayed());
		
		
		driver.findElement(By.name("search")).sendKeys("Mac");
		driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();
		driver.findElement(By.xpath("//i[@class='fa fa-home']")).click();
		Assert.assertTrue(driver.findElement(By.xpath("//div[@id='slideshow0']//div[contains(@class,'swiper-slide-active')]//img")).isDisplayed());
		
		
	}

}
