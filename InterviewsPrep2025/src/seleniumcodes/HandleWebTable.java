package seleniumcodes;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleWebTable 
{
	public static void main(String args[])
	{
		WebDriver driver = null;
		
		System.setProperty("webdriver.chrome.driver", "C:\\MyFiles\\Interviews\\Drivers\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.get("file:///C:/MyFiles/Interviews/InterviewsPrep2025/dynamic_web_table.html");
		
		try
		{
			WebElement table = driver.findElement(By.xpath("//table[@id='dynamicTable']"));
			if(table.isDisplayed())
			{
				List<WebElement> THeaders = driver.findElements(By.xpath("//table[@id='dynamicTable']//tr//th"));
				for(int i =0; i<THeaders.size();i++)
				{
					WebElement headers = THeaders.get(i);
					//System.out.println(headers.getText().trim());
					String header = headers.getText().trim();
					if(header.equals("Name"))
					{
						i++;
						List<WebElement> TDataRows = driver.findElements(By.xpath("//table[@id='dynamicTable']//tr//th[normalize-space()='"+header+"']//ancestor::table//tbody//tr"));
						for(int j=1; j<TDataRows.size();j++)
						{
							WebElement names = driver.findElement(By.xpath("//table[@id='dynamicTable']//tr//th[normalize-space()='"+header+"']//ancestor::table//tbody//tr["+j+"]//td["+i+"]"));
							String name = names.getText().trim();
							System.out.println("names :" +name);
						}
					}	
				}
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
			System.out.println("table element not found.");
		}
		driver.close();
	}
}
