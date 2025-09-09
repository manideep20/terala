package testBase;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class Baseclass {

	public WebDriver driver;
	public Logger logger;
	public Properties p;
	
	@BeforeClass
	@Parameters({"os","browser"})
	public void setUp(String os,String br) throws IOException {
		
		
		FileReader file = new FileReader("C:\\Users\\user\\eclipse-workspace\\OpenCart\\src\\test\\resources\\config.properties");
		p = new Properties();
		p.load(file);
		
		logger = LogManager.getLogger(this.getClass());
		if(br.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		}
		else if(br.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		}
		else if(br.equalsIgnoreCase("Edge")) {
			driver=new EdgeDriver();
		}
		else {
			System.out.println("No browser input");
			return;
		}
	
	
	driver.manage().deleteAllCookies();
	driver.get(p.getProperty("appurl"));
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
	}
	
	@AfterClass
	public void teardown() {
		driver.quit();
	}
	
	public String randomstring() {
		String randomstring = RandomStringUtils.randomAlphabetic(8);
		return randomstring;
	
	}
	
	public String randomnumber() {
		String randomnumner = RandomStringUtils.randomNumeric(5);
		return randomnumner;
	}
	
	public String Alphanumberic() {
		String randomstring = RandomStringUtils.randomAlphabetic(4);
		String randomnumner = RandomStringUtils.randomNumeric(4);
		return (randomstring+randomnumner);
	}
	
}