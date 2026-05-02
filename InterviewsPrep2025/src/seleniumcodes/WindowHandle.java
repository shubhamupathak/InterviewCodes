package seleniumcodes;

import java.util.Set;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandle
{
	public static void main(String args[])
	{
		try
		{
			WebDriver driver = null;
			System.setProperty("webdriver.chrome.driver", "C:\\MyFiles\\Interviews\\Drivers\\chromedriver-win64\\chromedriver.exe");
			driver = new ChromeDriver();
			driver.manage().deleteAllCookies();

			driver.get("file:///C:/MyFiles/Interviews/InterviewsPrep2025/files/candidate_form.html");

			//Frame handling - by webelement, id or name, index
			WebElement frame = driver.findElement(By.xpath("//iframe[@id='formFrame']"));
			driver.switchTo().frame(frame);

			WebElement forHeader = driver.findElement(By.xpath("//h2[normalize-space()='Fill Candidate Details']"));
			String header = forHeader.getText().trim();

			if(header.equals("Fill Candidate Details"))
			{
				driver.findElement(By.xpath("//input[@id='name']")).clear();
				driver.findElement(By.xpath("//input[@id='name']")).sendKeys("Minakshi");

				driver.findElement(By.xpath("//input[@id='education']")).clear();
				driver.findElement(By.xpath("//input[@id='education']")).sendKeys("BE");

				driver.findElement(By.xpath("//input[@id='address']")).clear();
				driver.findElement(By.xpath("//input[@id='address']")).sendKeys("USA");

				String formwindow = driver.getWindowHandle();
				System.out.println(formwindow);
				driver.findElement(By.xpath("//button[normalize-space()='Submit']")).click();
//				driver.switchTo().defaultContent();
				Thread.sleep(500);
				
				//Alert handling.
				Alert alert = driver.switchTo().alert();
				String success = driver.switchTo().alert().getText();
				System.out.println(success);
				alert.accept();
				//alert.dismiss();
				
				//window handling 
				Set<String> windows = driver.getWindowHandles();
				for (String window : windows) 
				{
					if(!window.equals(formwindow))
					{
						driver.switchTo().window(window);
						System.out.println(driver.getTitle());
					}
					
				}
				
				driver.findElement(By.xpath("//input[@id='search']")).clear();
				driver.findElement(By.xpath("//input[@id='search']")).sendKeys("Minakshi");	
				
				driver.close();
				driver.switchTo().window(formwindow);
				

			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}


	}
}
