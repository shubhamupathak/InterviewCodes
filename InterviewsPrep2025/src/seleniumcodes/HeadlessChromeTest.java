package seleniumcodes;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HeadlessChromeTest 
{
    public static void main(String[] args) 
    {
    	WebDriver driver = null;
        // Set Chrome options for headless mode
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless"); // Enable headless mode
        options.addArguments("--disable-gpu"); // Recommended for better performance
        options.addArguments("--window-size=1920,1080"); // Set screen size (optional)
        System.setProperty("webdriver.chrome.driver", "C:\\MyFiles\\Interviews\\Drivers\\chromedriver-win64\\chromedriver.exe");
        // Initialize WebDriver with ChromeOptions
        driver = new ChromeDriver(options);
        
        // Open a website
        driver.get("https://www.google.com");
        
        // Print the title to verify execution
        System.out.println("Title: " + driver.getTitle());

        // Close the browser
        driver.quit();
    }
}
