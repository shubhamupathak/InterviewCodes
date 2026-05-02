package InterviewAsked;
import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.io.Files;

public class TakeScreenshot 
{
	
	public static void main(String args[])
	{
		try
		{
			WebDriver driver = null;
			System.setProperty("webdriver.chrome.driver", "C:\\MyFiles\\Interviews\\Drivers\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
			driver = new ChromeDriver();
			
			driver.get("https://www.google.com/");
			TakesScreenshot ss = (TakesScreenshot)driver;
			File Type = ss.getScreenshotAs(OutputType.FILE);
			File Path = new File("C:\\MyFiles\\ScreenShots\\GTry.png");
			
			Files.copy(Type, Path);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}

}
