package Flaky_Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FlakyTest {

    @Test
    public void testLoginFlaky() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");

        // No wait here! If the page has not loaded yet, this line fails.
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // No wait here either! The Products page may not be ready yet.
        String title = driver.findElement(By.className("title")).getText();
        Assert.assertEquals(title, "Products");

        driver.quit();
    }
}

