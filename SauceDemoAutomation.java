package DemoProject;

import java.util.HashMap;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class SauceDemoAutomation {
	
	public static void main(String[] args) {
		
		ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-notifications");
        options.setExperimentalOption("prefs", new HashMap<String, Object>() {{
            put("credentials_enable_service", false);
            put("profile.password_manager_enabled", false);
        }});

        // Set up ChromeDriver
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Step 1: Open SauceDemo site
        driver.get("https://www.saucedemo.com/v1/");

        // Step 2: Login
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // Step 3: "Search" for a product (SauceDemo has no search bar,
        // so we simulate by locating a product directly)
        WebElement product = driver.findElement(By.xpath("//div[text()='Sauce Labs Backpack']"));

        // Step 4: Add product to cart
        driver.findElement(By.className("btn_inventory")).click();

        // Step 5: Verify cart count
        String cartCount = driver.findElement(By.className("shopping_cart_badge")).getText();
        if (cartCount.equals("1")) {
            System.out.println("Test Passed: Cart count is correct");
        } else {
            System.out.println("Test Failed: Expected cart count 1 but got " + cartCount);
        }

        // Close browser
        driver.quit();
    }

}
