package Automation.BDDFramework;



//import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.io.InputStream;


public class Base {
	public static WebDriver driver;
	public static Properties prop;
	public static String imgPath;  // the path to store the screenshot
	public static boolean wantScreenShot;
	public static Integer waitTimer;
	
	//BrowserStack
	public static final String USERNAME = "oliverxu2";
	public static final String AUTOMATE_KEY = "SRb3UqakNohyCGt5q53p";
	public static final String URL = "https://" + USERNAME + ":" + AUTOMATE_KEY + "@hub-cloud.browserstack.com/wd/hub";	
	
	public void takeSnapShot(WebDriver webdriver, String fileWithPath) throws Exception{
        //Convert web driver object to TakeScreenshot
        TakesScreenshot scrShot =((TakesScreenshot)webdriver);

        //Call getScreenshotAs method to create image file
        File SrcFile=scrShot.getScreenshotAs(OutputType.FILE);

        //Move image file to new destination
        File DestFile=new File(fileWithPath);

        //Copy file at destination
        //FileUtils.copyFile(SrcFile, DestFile);
        FileHandler.copy(SrcFile, DestFile);
        
        // sleep 500 ms
        Thread.sleep(500);
    }
	
	public String imgFile(String configuredImgPath) {
		String screenshotDirectory = configuredImgPath;
		if (screenshotDirectory == null || screenshotDirectory.trim().isEmpty()) {
			screenshotDirectory = System.getProperty("java.io.tmpdir") + File.separator + "BDDFramework" + File.separator + "screenshots";
		}

		// Relative paths work on both macOS and Windows.
		File directory = new File(screenshotDirectory);
		if (!directory.exists() && !directory.mkdirs() && !directory.isDirectory()) {
			throw new IllegalStateException("Could not create screenshot directory: " + directory.getAbsolutePath());
		}

		LocalDateTime myDateObj = LocalDateTime.now();
		DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("MMdd_HH-mm-ss");
		String formattedDate = myDateObj.format(myFormatObj);

		return new File(directory, "TER_" + formattedDate + ".jpg").getAbsolutePath();
	}
	
	public static Properties getConfig() throws IOException
	{
		prop=new Properties();
		try (InputStream input = Base.class.getResourceAsStream("global.properties")) {
			if (input == null) {
				throw new IOException("Could not find Automation/BDDFramework/global.properties on the test classpath");
			}
			prop.load(input);
		}

		// -DwantScreenShot=true and -Dheadless=true override global.properties.
		String wantScreenShotOverride = System.getProperty("wantScreenShot");
		if (wantScreenShotOverride != null) {
			prop.setProperty("wantScreenShot", wantScreenShotOverride);
		}
		String headlessOverride = System.getProperty("headless");
		if (headlessOverride != null) {
			prop.setProperty("headless", headlessOverride);
		}
		return prop;		
	}
	
	public static WebDriver getDriver() throws IOException
	{
		prop = Base.getConfig();
		
		String url;
		String browserType;
		String chromeDriver;
		String geckoDriver;
		String edgeDriver;
		
		Boolean maxWindow;
		Boolean flagMobileEmulation;
		Boolean headless;
		String mobileEmuDeviceName;
		Integer implicitWaitTime;
		
		url = prop.getProperty("url");
		browserType = prop.getProperty("browserType");
		chromeDriver = prop.getProperty("chromeDriver");
		geckoDriver = prop.getProperty("geckoDriver");
		edgeDriver = prop.getProperty("edgeDriver");
		mobileEmuDeviceName = prop.getProperty("mobileEmuDeviceName");
		
		maxWindow = Boolean.parseBoolean(prop.getProperty("maxWindow"));
		flagMobileEmulation = Boolean.parseBoolean(prop.getProperty("flagMobileEmulation"));
		headless = Boolean.parseBoolean(prop.getProperty("headless", "false"));

	    implicitWaitTime = Integer.valueOf(prop.getProperty("implicitWaitTime"));
		
	    
	    if (browserType.equals("Chrome")) {
	    	// set driver as Chrome
			ChromeOptions options = new ChromeOptions();
			
			// set Chrome mobileEmulation
			if (flagMobileEmulation) {
				Map<String, String> mobileEmulation = new HashMap<String, String>();
				mobileEmulation.put("deviceName", mobileEmuDeviceName);
				options.setExperimentalOption("mobileEmulation", mobileEmulation);
			}
	
			// maximize window
			if (maxWindow) {
				options.addArguments("--start-maximized");
			}
		
			// headless
			headless = Boolean.parseBoolean(prop.getProperty("headless"));
			if (headless) {
				options.addArguments("--headless=new");
				options.addArguments("--window-size=1920,1080");
				options.addArguments("--disable-gpu");
				options.addArguments("--no-sandbox");
			}
			
			if (chromeDriver != null && new File(chromeDriver).isFile()) {
				System.setProperty("webdriver.chrome.driver", chromeDriver);
			}
			driver=new ChromeDriver(options);
			
		} else if (browserType.equals("Firefox")) {
			if (geckoDriver != null && new File(geckoDriver).isFile()) {
				System.setProperty("webdriver.gecko.driver", geckoDriver);
			}
			driver = new FirefoxDriver();
	    	
	    	if (maxWindow) {
	    		driver.manage().window().maximize();
			}
	    } else if (browserType.equals("Edge")) {
	    	// set driver as Edge
	    	if (edgeDriver != null && new File(edgeDriver).isFile()) {
	    		System.setProperty("webdriver.edge.driver", edgeDriver);
	    	}
	    	driver = new EdgeDriver();
	    	driver.navigate().to(url);
	    	
	    } else if (browserType.equals("BrowserStack")) {
	        DesiredCapabilities caps = new DesiredCapabilities();
	        
	        // iOS common
	        
	        caps.setCapability("browserName", "iPhone");  // firefox, chrome, internet explorer, safari, opera, edge, iPad, iPhone, android
	        caps.setCapability("realMobile", "true");
	        //caps.setCapability("nativeWebTap", true); // to resolve the strange issue for iOS witness name text field.	        
	        
	        // iPhone 6
	        //caps.setCapability("os_version", "11");
	        //caps.setCapability("device", "iPhone 6");
	       
	        
	        // iPhone 7
	        caps.setCapability("os_version", "12");
	        caps.setCapability("device", "iPhone 7");
	        
	        
	        // iPhone 8 Plus
	        //caps.setCapability("os_version", "11");
	        //caps.setCapability("device", "iPhone 8 Plus");
	        
	        //ipad
	        //caps.setCapability("os_version", "13");
	        //caps.setCapability("device", "iPad 7th");
	        //caps.setCapability("device", "iPhone XS");
	        
	        
	        // android
	        /*
		    caps.setCapability("browserName", "android");
		    caps.setCapability("device", "Samsung Galaxy S8");
		    caps.setCapability("realMobile", "true");
		    caps.setCapability("os_version", "7.0");
		   */

	        
	        // desktop Apple
		    /*
	        caps.setCapability("os", "OS X");
	        caps.setCapability("os_version", "Catalina");
	        //caps.setCapability("browser", "Safari");
	        //caps.setCapability("browser_version", "13.0");
	        caps.setCapability("browser", "Chrome");
	        caps.setCapability("browser_version", "80.0 beta");
	        */
	        
	        // common part
	        //caps.setCapability("browserstack.use_w3c", "true"); //Run your Selenium tests in W3C mode
	        caps.setCapability("browserstack.appium_version", "1.16.0");
	        caps.setCapability("browserstack.local", "true"); //local testing
		    caps.setCapability("project", "ISDO"); // project
		    caps.setCapability("build", "Sprint7"); // build
		    caps.setCapability("name", "iPhone-Sample"); // identifier for the test run
	        
	        driver = new RemoteWebDriver(new URL(URL), caps);
	    	
	    }	
	    
	    // set the implicit wait timer in the unit of SECONDS
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWaitTime));
   	 
	    // open the url
	    if (!browserType.equals("Edge")) {
	    	driver.get(url);
	    }
   	    
  	    return driver;		
	}
	
}

