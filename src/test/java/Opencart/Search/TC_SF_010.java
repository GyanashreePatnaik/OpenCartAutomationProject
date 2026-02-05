package Opencart.Search;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_SF_010 extends BaseTest {

    @Test
    public void ValidateListandGridviewswhenMultipleProductsAreDisplayedInTheSearchResults() {

        driver.findElement(By.name("search")).sendKeys("Mac");
        driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();

        
        driver.findElement(By.id("list-view")).click();

        Assert.assertTrue(driver.findElement(By.xpath("//a[text()='iMac']")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.xpath("//a[text()='MacBook']")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.xpath("//a[text()='MacBook Air']")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.xpath("//a[text()='MacBook Pro']")).isDisplayed());

        
        driver.findElement(By.id("grid-view")).click();

        Assert.assertTrue(driver.findElement(By.xpath("//a[text()='iMac']")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.xpath("//a[text()='MacBook']")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.xpath("//a[text()='MacBook Air']")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.xpath("//a[text()='MacBook Pro']")).isDisplayed());
    }
}
