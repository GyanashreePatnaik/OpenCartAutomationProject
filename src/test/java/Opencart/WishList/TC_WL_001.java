package Opencart.WishList;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseTest;

public class TC_WL_001 extends BaseTest {

    @BeforeMethod
    public void LoginToApplication() {

        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.xpath("//a[text()='Login']")).click();

        driver.findElement(By.id("input-email")).sendKeys("sona.rani@gmail.com");
        driver.findElement(By.id("input-password")).sendKeys("sona123");
        driver.findElement(By.xpath("//input[@value='Login']")).click();
    }

    @Test
    public void ValidateAddingAProductToWishListPageFromTheProductThatIsDisplayedInTheRelatedProductsSectionOfProductDisplayPage() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));

        // 🔹 Search for product
        driver.findElement(By.name("search")).sendKeys("iMac");
        driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();

        // 🔹 Click product image (MORE STABLE than text link)
        WebElement productImage = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='product-thumb']//img[@title='iMac']"))
        );
        productImage.click();

        // 🔹 Verify Related Products section
        Assert.assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h3[text()='Related Products']")
                )).isDisplayed()
        );

        // 🔹 Click Add to Wish List from Related Products
        WebElement wishListButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(@onclick,\"wishlist.add('42')\")]")
                )
        );

        // Scroll into view for safety
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", wishListButton);
        wishListButton.click();

        // 🔹 Verify success message
        Assert.assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[contains(@class,'alert-success') and contains(.,'Success: You have added')]")
                )).isDisplayed()
        );
    }
}
