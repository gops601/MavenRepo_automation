package base;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;

public class TestBase {

	protected WebDriver driver;
	Properties prop;
	
	public void redProp() throws IOException
	{
		FileReader fobj =new FileReader("D:\\AutomationTestingCodes\\Day06_mavenstart\\src\\test\\resources\\config.properties");
		prop=new Properties();
		prop.load(fobj);
	}
	
	@BeforeTest
	public void testConfig() throws IOException
	 {
		redProp();
		driver=new ChromeDriver();
		driver.get(prop.getProperty("url"));
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	 }
}
