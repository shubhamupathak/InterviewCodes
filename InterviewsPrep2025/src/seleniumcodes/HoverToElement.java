package seleniumcodes;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.chrome.ChromeDriver;

public class HoverToElement 
{
	public static void main(String args[])
	{
		WebDriver driver = null;
		System.setProperty("webdriver.chrome.driver", "C:\\MyFiles\\Interviews\\Drivers\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("https://www.browserstack.com/guide/mouse-hover-in-selenium");
		driver.manage().window().maximize();
		WebElement ProductButton = driver.findElement(By.xpath("//button[@id='products-dd-toggle']"));
		Actions action = new Actions(driver);
		action.moveToElement(ProductButton).perform();
		
		WebElement AppTestTitle = driver.findElement(By.xpath("//span[normalize-space()='App Testing']"));
		action.moveToElement(AppTestTitle).perform();
		
		WebElement AppLive = driver.findElement(By.xpath("//span[normalize-space()='App Live']"));
		AppLive.click();
	}
	

}
