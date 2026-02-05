package Opencart.CheckOut;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_CO_004 extends BaseTest{
	
	@Test
	public void ValidateNavigatingToCheckoutPageUsingCheckoutOptionInTheCartBlock () {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));
		 
	    
	driver.findElement(By.xpath("//button[contains(@onclick,\"cart.add('43')\")]//span[text()='Add to Cart']")).click();
		
	wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(@class,'dropdown-toggle') and contains(@class,'btn-inverse')]\r\n"
			+ ""))).click();
	wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//strong[normalize-space()='Checkout']"))).click();
	
	
	}

}
