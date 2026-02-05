package Opencart.Search;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_SF_016 extends BaseTest {
	
	@Test
	public void ValidatePageHeadingPageURLAndPageTitleOfTheSearchPage () {
		
		driver.findElement(By.name("search")).sendKeys("Mac");
	    driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();
	    
	    String expectedHeading = "Search - Mac";
	    Assert.assertEquals(driver.findElement(By.xpath("//h1[text()='Search - Mac']")).getText(), expectedHeading);
		
	    String expectedTitle = "Search - Mac";
	    Assert.assertEquals(driver.getTitle(), expectedTitle);
	    
	    String expectedURL = "https://opencart.abstracta.us/index.php?route=product/search&search=Mac";
		Assert.assertEquals(driver.getCurrentUrl(),expectedURL);
	}

}
