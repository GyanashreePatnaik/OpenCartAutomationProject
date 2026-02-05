package Opencart.WishList;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_WL_002 extends BaseTest {

    @BeforeMethod
    public void LoginToApplication() {

        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.xpath("//a[text()='Login']")).click();

        driver.findElement(By.id("input-email")).sendKeys("sona.rani@gmail.com");
        driver.findElement(By.id("input-password")).sendKeys("sona123");
        driver.findElement(By.xpath("//input[@value='Login']")).click();
    }

    @Test
    public void ValidateAddingAProductToWishListFromFeaturedSection() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Go to Home page
        driver.findElement(By.xpath("//i[@class='fa fa-home']")).click();

        // Verify Featured section
        Assert.assertTrue(
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h3[text()='Featured']")
            )).isDisplayed()
        );

        // Click FIRST wishlist icon from Featured products
        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("(//h3[text()='Featured']/following::button[contains(@onclick,'wishlist.add')])[1]")
        )).click();

        // Verify success message
        Assert.assertTrue(
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(@class,'alert-success') and contains(.,'Success')]")
            )).isDisplayed()
        );
    }
}
