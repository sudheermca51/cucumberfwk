package mmp.helper;

import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class FrameworkLibrary {
	protected  WebDriver driver;
	protected Properties pro;
	 
	public void instantiateDriver() throws IOException
	{
		ProjectConfiguration pConfig = new ProjectConfiguration();
		pro = pConfig.loadProperties();
		String browser = pro.getProperty("browserType");
	 
		if(browser.equals("chrome"))
		{
		//	ChromeOptions options = new ChromeOptions();
		//	options.addArguments("--remote-allow-origins=*");
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			 
		}
		else if(browser.equals("firefox"))
		{
			driver = new FirefoxDriver();
		}
		else if(browser.equals("edge"))
		{
			driver = new EdgeDriver();
		}
		driver.get(pro.getProperty("patientURL"));
		 
		 
	}
}
