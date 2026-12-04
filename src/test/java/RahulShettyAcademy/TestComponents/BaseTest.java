package RahulShettyAcademy.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;
import java.util.UUID;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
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
	
	public WebDriver initializeDriver() throws Exception {
		
		final Properties properties = new Properties();
		//Convert properties file into input stream object
		FileInputStream fis = new FileInputStream("D:\\Automation\\Workspace2\\SeleniumFrameworkDesign\\src\\main\\java\\RahulShettyAcademy\\Resources\\GlobalData.properties");
		properties.load(fis); //send file as input stream object and load into properties object for further implementation.
		//String browserName = properties.getProperty("browser");
		
		//we can use java ternary operator to decide if we want to drive browser name from maven or properties file.
		final String browserName = System.getProperty("browser")!= null ? System.getProperty("browser") : properties.getProperty("browser");  
		final String globalTimeout = properties.getProperty("timeout");
		
		
		if (browserName.contains("chrome")) {
	
			ChromeOptions options = new ChromeOptions();
			WebDriverManager.chromedriver().setup();
			
			if(browserName.contains("headless")) {
				options.addArguments("headless");
			}
			
			driver = new ChromeDriver(options);
			
			//In headless mode - run browser in maximize mode/full screen
			driver.manage().window().setSize(new Dimension(14400, 900)); 

		} else if(browserName.contains("firefox")) {
			
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
			
		} else if(browserName.contains("edge")) {
			
			WebDriverManager.edgedriver().setup();			
			driver = new EdgeDriver();
		}
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Long.parseLong(globalTimeout)));
		driver.manage().window().maximize();
		
		return driver;
	}
	
	
	//Reusable method to drive the data from json file with HashMap dataprovider
    public List<HashMap<String, String>> getJsonDataToMap(String filePath) throws Exception {
		
		//Read json to string
		//StandardCharsets.UTF_8 - standard Encoding format - standard way of converting 
		String jsonContent = FileUtils.readFileToString(new File(filePath), StandardCharsets.UTF_8);
		
		//String to HashMap - Jackson Databind - a dependency which can help us to convert the string content into HashMap
		ObjectMapper mapper = new ObjectMapper();
		
		//Go and create two Hashmaps as two datasets present in json file and put them into a List
		List<HashMap<String,String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>() {});
		
		return data; //List of HashMap - {map, map}	
	}
	
    //Screenshot utility
    public String getScreenshot(String testAndProductName, WebDriver driver) throws Exception {
    	
    	TakesScreenshot ts = (TakesScreenshot)driver;
    	File sourceFile = ts.getScreenshotAs(OutputType.FILE);
    	String screenshotName = testAndProductName + "_" + UUID.randomUUID() + ".png";  //UUID - guarantees a practically unique filename.
    	File destinationFile = new File("D:\\Automation\\Workspace2\\SeleniumFrameworkDesign\\Reports\\"+ screenshotName);
    	FileUtils.copyFile(sourceFile, destinationFile);
		
    	//ultimately returns the path where screenshot is stored in local system
    	return "D:\\Automation\\Workspace2\\SeleniumFrameworkDesign\\Reports\\"+ screenshotName;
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
