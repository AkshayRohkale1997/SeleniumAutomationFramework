package RahulShettyAcademy.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import RahulShettyAcademy.pageobjects.LandingPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	
	public  WebDriver driver;
	public LandingPage landingPage;
	
	public WebDriver initializeDriver() throws IOException {
		
		Properties properties = new Properties();
		//Convert properties file into input stream object
		FileInputStream fis = new FileInputStream("D:\\Automation\\Workspace2\\SeleniumFrameworkDesign\\src\\main\\java\\RahulShettyAcademy\\Resources\\GlobalData.properties");
		properties.load(fis); //send file as input stream object
		//String browserName = properties.getProperty("browser");
		String browserName = System.getProperty("browser")!=null ? System.getProperty("browser") : properties.getProperty("browser");  //java ternary operator
		
		if (browserName.equalsIgnoreCase("chrome")) {
			
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();

		} else if(browserName.equalsIgnoreCase("firefox")) {
			
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();

		} else if(browserName.equalsIgnoreCase("edge")) {
			
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
		}
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		
		return driver;
	}
	
	
	//Reusable method to drive the data from json file with HashMap dataprovider
    public List<HashMap<String, String>> getJsonDataToMap(String filePath) throws Exception {
		
		//Read json to string
		//StandardCharsets.UTF_8 - standard Encoding format - standard way of converting 
		String jsonContent = FileUtils.readFileToString(new File(filePath), StandardCharsets.UTF_8);
		
		//String to HashMap - Jackson Databind - a dependency which can help us to convert the string content into HashMap
		ObjectMapper  mapper = new ObjectMapper();
		
		//Go and create two Hashmaps as two datasets present in json file and put them into a List
		List<HashMap<String,String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>() {
		});
		
		return data; //List of HashMap - {map, map}	
	}
	
    //Screenshot utility
    public String getScreenshot(String testCaseName, WebDriver driver) throws Exception {
    	
    	TakesScreenshot ts = (TakesScreenshot)driver;
    	File source = ts.getScreenshotAs(OutputType.FILE);
    	File file = new File("D:\\Automation\\Workspace2\\SeleniumFrameworkDesign\\Reports\\"+ testCaseName +".png");
    	FileUtils.copyFile(source, file);
		
    	//ultimately returns the path where screenshot is stored in local system
    	return "D:\\Automation\\Workspace2\\SeleniumFrameworkDesign\\Reports\\"+ testCaseName +".png";
    }
    
    
	@BeforeMethod(alwaysRun = true)
	public LandingPage launchApplication() throws Exception {
		
		driver = initializeDriver();
		landingPage = new LandingPage(driver);
		landingPage.goTo(); 
		return landingPage;
	}
	
	@AfterMethod(alwaysRun = true)
	public void tearDown() throws Exception {
		Thread.sleep(2000);
		driver.close();
	}
}
