package Base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opencart.abstracta.us/");

        // ---- COMMON CODE (WRITE ONCE) ----
        try {
            driver.findElement(By.xpath("//button[contains(text(), 'Advance')]")).click();
            driver.findElement(By.xpath("//a[@id='proceed-link']")).click();
        } catch (Exception e) {
            // If popup doesn't appear, test should continue
        }
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
