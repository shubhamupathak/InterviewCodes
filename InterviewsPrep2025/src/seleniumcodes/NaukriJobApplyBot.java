package seleniumcodes;

import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class NaukriJobApplyBot 
{
    public static void main(String[] args) 
    {
    	WebDriver driver = null;
    	List<String> windowsList = null;
        System.setProperty("webdriver.chrome.driver", "C:\\MyFiles\\Interviews\\Drivers\\chromedriver-win64\\chromedriver.exe");
        //driver = new ChromeDriver();
        // Use Chrome profile where you're logged in
        ChromeOptions options = new ChromeOptions();
        options.addArguments("user-data-dir=C:\\Users\\shubh\\AppData\\Local\\Google\\Chrome\\User Data\\Default");

        driver = new ChromeDriver(options);
        //driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        
        try
        {
        	// Navigate to Naukri.com
        	driver.get("https://www.naukri.com");
        	driver.manage().window().maximize();
        	Thread.sleep(200);
        	driver.manage().deleteAllCookies();
        	//login to naukri [Shubhamp]
        	driver.findElement(By.xpath("//a[@id='login_Layer' and normalize-space()='Login']")).click();
        	Thread.sleep(200);
        	driver.findElement(By.xpath("//label[normalize-space()='Email ID / Username']/parent::div//input")).sendKeys("shubhamupathak@gmail.com");
        	driver.findElement(By.xpath("//input[@type='password']")).sendKeys("Shubham@1197");
        	driver.findElement(By.xpath("//button[@type='submit']")).click();
        	//===========================
        	
        	Thread.sleep(5000);
        	driver.findElement(By.xpath("//span[@class='nI-gNb-sb__placeholder']")).click();
        	WebElement searchBox = driver.findElement(By.xpath("//input[@class='suggestor-input ' and contains(@placeholder,'Enter keyword')]"));
        	searchBox.sendKeys("QA Automation, QA Manual Testing, Software Testing");

        	WebElement locationBox = driver.findElement(By.xpath("//input[@class='suggestor-input ' and @placeholder='Enter location']"));
        	locationBox.sendKeys("Pune");

        	//Experience dropdown - Shubhamp
        	driver.findElement(By.xpath("//span[@class='ni-gnb-icn ni-gnb-icn-expand-more']")).click();
        	String experience = "2 years";
        	WebElement experienceDropdown = driver.findElement(By.xpath("//div[@id='sa-dd-scrollexperienceDD']//ul//div//span[normalize-space()='"+experience+"']"));
        	experienceDropdown.click();

        	WebElement searchButton = driver.findElement(By.xpath("//button//span[normalize-space()='Search']"));
        	searchButton.click();
        	Thread.sleep(2000);
        	// Apply filters
        	// Example: Freshness filter
        	WebElement freshnessFilter = driver.findElement(By.xpath("//div[@class='styles_filterOptns__1vq77' and @data-filter-id='freshness']"));
        	freshnessFilter.click();
        	String SelectFreshness = "Last 1 day";
        	List<WebElement> FreshnessOptions = driver.findElements(By.xpath("//ul[@data-filter-id='freshness']//li"));
        	for (WebElement webElement : FreshnessOptions) 
        	{
				String option = webElement.getText().trim();
				if(SelectFreshness.equals(option))
				{
					WebElement freshnessOption = driver.findElement(By.xpath("//ul[@data-filter-id='freshness']//li[@title='"+option+"']"));
		        	freshnessOption.click();
				}
			}

        	Thread.sleep(2000);
        	// Example: Role Category filter
        	WebElement ViewMoreCategories = driver.findElement(By.xpath("//span[normalize-space()='Role category']//ancestor::div[@class='styles_filterContainer__4aQaD']//span[normalize-space()='View More']"));
        	ViewMoreCategories.click();
        	
        	String JobCat[] = {"Software Development","Quality Assurance and Testing","Engineering"};
        	for (String jobcategory : JobCat) 
        	{
        		System.out.println(jobcategory);
				List<WebElement> JC = driver.findElements(By.xpath("//div[@class='swiper-wrapper']//label//p//span[1]"));
				for (WebElement jc : JC) 
				{
					String uiJobCategory = jc.getText().trim();
					System.out.println(uiJobCategory);
					if(jobcategory.equals(uiJobCategory))
					{
						WebElement checkbox = driver.findElement(By.xpath("//div[@class='swiper-wrapper']//label//p//span[normalize-space()='"+uiJobCategory+"']//ancestor::label//i"));
						if(!checkbox.isSelected())
						{
							checkbox.click();
						}
					}
				}
				
			}
        	try
        	{
        		WebElement ClickApplyJC = driver.findElement(By.xpath("//div[@class='styles_filter-apply-btn__MDAUd ' and normalize-space()='Apply']"));
            	ClickApplyJC.click();
        	}
        	catch(NoSuchElementException e)
        	{
        		System.out.println("Element not found.");
        	}
        	

        	// Wait for filters to apply and results to load
        	Thread.sleep(5000);

        	// Iterate through job listings
        	List<WebElement> jobListings = driver.findElements(By.xpath("//div[@class=' row1']"));
        	for (WebElement job : jobListings)
        	{
        		job.click();
//        		Set<String> handles = driver.getWindowHandles();//return set of all windows
//                String currentHandle = driver.getWindowHandle();//return current window
                /*for (String handle : handles) 
                {
                    if (!handle.equals(currentHandle)) 
                    {
                        driver.switchTo().window(handle);  // Switch to new tab
                        break;
                    }
                }*/
                windowsList = new ArrayList<>(driver.getWindowHandles());
				driver.switchTo().window(windowsList.get(1));  // Index 1 represents the third window
				System.out.println("Switched to second window: " + driver.getTitle());
				
				try
				{
					WebElement ApplyJob = driver.findElement(By.xpath("//section[@id='job_header']//button[@id='company-site-button'] | //section[@id='job_header']//button[@id='apply-button']"));
					String applyjob = ApplyJob.getText().trim();
					
					if(applyjob.equals("Apply"))
					{
						ApplyJob.click();
						try
						{
							List<WebElement> Questions = driver.findElements(By.xpath("//div[@class='chatbot_MessageContainer']//div[@class='botMsg msg ']//span"));
							for (WebElement Que : Questions) 
							{
								String Question = Que.getText().trim();
								switch(Question)
								{
								case "How many years of experience do you have in Manual Testing?" :
									String IsAnswer1 = "Yes";
									if(IsAnswer1.equals("Yes"))
									{
										WebElement Answer1 = driver.findElement(By.xpath("//div[@class='chatbot_MessageContainer']//div[@class='botMsg msg ']//span//ancestor::div[@class='chatbot_MessageContainer']//div[contains(@id,'userInput__')]"));
										Answer1.sendKeys("1");
										driver.findElement(By.xpath("//div[@class='sendMsgbtn_container']//div[@class='sendMsg']")).click();
									}
									else
									{
										try
										{
											WebElement SkipQue2 = driver.findElement(By.xpath("//div[@class='chipsContainer']//span[normalize-space()='Skip this question']"));
											SkipQue2.click();
										}
										catch(NoSuchElementException e)
										{
											System.out.println("Skip question not found.");
										}
									}
									break;
								case "How many years of experience in Data Base Testing ?":

									String IsAnswer2 = "Yes";
									if(IsAnswer2.equals("Yes"))
									{
										WebElement Answer2 = driver.findElement(By.xpath("//div[@class='chatbot_MessageContainer']//div[@class='botMsg msg ']//span//ancestor::div[@class='chatbot_MessageContainer']//div[contains(@id,'userInput__')]"));
										Answer2.sendKeys("0");
										driver.findElement(By.xpath("//div[@class='sendMsgbtn_container']//div[@class='sendMsg']")).click();
									}
									else
									{
										try
										{
											WebElement SkipQue2 = driver.findElement(By.xpath("//div[@class='chipsContainer']//span[normalize-space()='Skip this question']"));
											SkipQue2.click();
										}
										catch(NoSuchElementException e)
										{
											System.out.println("Skip question not found.");
										}
									}
									break;
								case "Qualification with Specialization ?" :
									String IsAnswer3 = "Yes";
									if(IsAnswer3.equals("Yes"))
									{
										WebElement Answer3 = driver.findElement(By.xpath("//div[@class='chatbot_MessageContainer']//div[@class='botMsg msg ']//span//ancestor::div[@class='chatbot_MessageContainer']//div[contains(@id,'userInput__')]"));
										Answer3.sendKeys("BE Computer");
										driver.findElement(By.xpath("//div[@class='sendMsgbtn_container']//div[@class='sendMsg']")).click();
									}
									else
									{
										try
										{
											WebElement SkipQue3 = driver.findElement(By.xpath("//div[@class='chipsContainer']//span[normalize-space()='Skip this question']"));
											SkipQue3.click();
										}
										catch(NoSuchElementException e)
										{
											System.out.println("Skip question not found.");
										}
									}
									break;
								case "What is Your Domain?" :
									String IsAnswer4 = "Yes";
									if(IsAnswer4.equals("Yes"))
									{
										WebElement Answer4 = driver.findElement(By.xpath("//div[@class='chatbot_MessageContainer']//div[@class='botMsg msg ']//span//ancestor::div[@class='chatbot_MessageContainer']//div[contains(@id,'userInput__')]"));
										Answer4.sendKeys("US Banking");
										driver.findElement(By.xpath("//div[@class='sendMsgbtn_container']//div[@class='sendMsg']")).click();
									}
									else
									{
										try
										{
											WebElement SkipQue4 = driver.findElement(By.xpath("//div[@class='chipsContainer']//span[normalize-space()='Skip this question']"));
											SkipQue4.click();
										}
										catch(NoSuchElementException e)
										{
											System.out.println("Skip question not found.");
										}
									}
									break;
								case "What is Your Current Location?" :
									String IsAnswer5 = "Yes";
									if(IsAnswer5.equals("Yes"))
									{
										WebElement Answer5 = driver.findElement(By.xpath("//div[@class='chatbot_MessageContainer']//div[@class='botMsg msg ']//span//ancestor::div[@class='chatbot_MessageContainer']//div[contains(@id,'userInput__')]"));
										Answer5.sendKeys("Pune");
										driver.findElement(By.xpath("//div[@class='sendMsgbtn_container']//div[@class='sendMsg']")).click();
									}
									else
									{
										try
										{
											WebElement SkipQue5 = driver.findElement(By.xpath("//div[@class='chipsContainer']//span[normalize-space()='Skip this question']"));
											SkipQue5.click();
										}
										catch(NoSuchElementException e)
										{
											System.out.println("Skip question not found.");
										}
									}
									break;
								}
							}
						}
						catch(NoSuchElementException e)
						{
							//div[contains(@id,'userInput__')]
							System.out.println("Question not available.");
						}
					}
					else
					{
						driver.close();
						driver.switchTo().window(windowsList.get(0));
					}
				}
				catch(NoSuchElementException e)
	        	{
	        		System.out.println("Element not found.");
	        	}
        	}
        }
        catch(Exception e)
        {
        	e.printStackTrace();
        }
        finally 
        {
            // Close the browser
            driver.quit();
        }
    }
}