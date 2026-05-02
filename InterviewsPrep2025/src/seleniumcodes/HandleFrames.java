package seleniumcodes;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//https://www.selenium.dev/documentation/webdriver/interactions/frames/
public class HandleFrames 
{
	public static void main(String args[])
	{
		WebDriver driver = null;
		System.setProperty("webdriver.chrome.driver", "C:\\MyFiles\\Interviews\\Drivers\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		
		driver.get("file:///C:/MyFiles/Interviews/InterviewsPrep2025/files/candidate_form.html");
		
		//Frame handling - by webelement, id or name, index
		WebElement frame = driver.findElement(By.xpath("//iframe[@id='formFrame']"));
		driver.switchTo().frame(frame);
		//driver.switchTo().frame(0);
		
		WebElement forHeader = driver.findElement(By.xpath("//h2[normalize-space()='Fill Candidate Details']"));
		String header = forHeader.getText().trim();
		
		if(header.equals("Fill Candidate Details"))
		{
			driver.findElement(By.xpath("//input[@id='name']")).clear();
			driver.findElement(By.xpath("//input[@id='name']")).sendKeys("Nutan");
			
			driver.findElement(By.xpath("//input[@id='education']")).clear();
			driver.findElement(By.xpath("//input[@id='education']")).sendKeys("BE");
			
			driver.findElement(By.xpath("//input[@id='address']")).clear();
			driver.findElement(By.xpath("//input[@id='address']")).sendKeys("Gandhinagar, Gujrat");
		}
		
		driver.switchTo().defaultContent();
		
	}
}
