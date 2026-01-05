package automationEngine;
 
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
 
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.UnexpectedAlertBehaviour;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
 
import io.github.bonigarcia.wdm.WebDriverManager;
import utilities.CommonUtilities;
import utilities.ConstantVariables;
import utilities.ExtentReportBuilder;
 
public class ApplicationSetup extends ExtentReportBuilder {
	public static Logger log = LogManager.getLogger(ApplicationSetup.class.getName());
 
	// public static WebDriver driver;
	public CommonUtilities objCU = new CommonUtilities();
 
	public static String testURL;
	public static String UID;
	public static String PAS;
	public static WebDriver driver;
	public static String filepath = System.getProperty("user.dir") + "\\src\\main\\resources\\datapool\\"
			+ "EnvData.properties";
	public static String browserName;
	public static String environmentName;
	static String downloadpath;
	public static String groupsDetails;
	public static String testingMethod;
 
	@BeforeTest(alwaysRun = true)
	@Parameters({ "environment", "browser", "nodeUrl", "groups", "testing" })
	public synchronized void init(@Optional("") String environment, @Optional("") String browser,
			@Optional("") String nodeUrl, @Optional("") String groups, @Optional("") String testing) throws Exception {
 
		// default to DEVURL if nothing chosen
		testURL = objCU.readPropertyFileEnvProperty("DEVURL");
		environmentName = environment;
 
		System.out.println("URL is for testing before opening browser:   " + testURL);
 
		switch (environmentName) {
		case "QA":
			testURL = objCU.readPropertyFileEnvProperty(ConstantVariables.QAURL);
			UID = objCU.readPropertyFileEnvProperty(ConstantVariables.QAUID);
			PAS = objCU.readPropertyFileEnvProperty(ConstantVariables.QAPAS);
			break;
 
		case "Dev":
			testURL = objCU.readPropertyFileEnvProperty(ConstantVariables.DEVURL);
			UID = objCU.readPropertyFileEnvProperty(ConstantVariables.DEVUID);
			PAS = objCU.readPropertyFileEnvProperty(ConstantVariables.DEVPAS);
			break;
 
		case "PROD":
			testURL = objCU.readPropertyFileEnvProperty(ConstantVariables.PRODURL);
			UID = objCU.readPropertyFileEnvProperty(ConstantVariables.PRODUID);
			PAS = objCU.readPropertyFileEnvProperty(ConstantVariables.PRODPAS);
			break;
 
		case "Other":
			testURL = objCU.readPropertyFileEnvProperty(ConstantVariables.OTHERURL);
			UID = objCU.readPropertyFileEnvProperty(ConstantVariables.OTHERUID);
			PAS = objCU.readPropertyFileEnvProperty(ConstantVariables.OTHERPAS);
			break;
		}
		System.out.println("URL for testing :  " + testURL);
 
		startBrowser(browser, nodeUrl);
 
		if (testing.equalsIgnoreCase("UI")) {
			driver.get(testURL);
		}
 
		ExtentReportBuilder.initExtentReport();
	}
 
	@SuppressWarnings("deprecation")
	public WebDriver startBrowser(String browser, String nodeUrl) {
		int wt = Integer.parseInt(objCU.readPropertyFile(filepath, ConstantVariables.TIMEOUTWAIT));
		log.debug("Timeout time set to : = " + wt);
 
		DesiredCapabilities capabilities = new DesiredCapabilities();
		String SelGridValue = objCU.readPropertyFile(filepath, ConstantVariables.GRID);
		String headLessValue = objCU.readPropertyFile(filepath, ConstantVariables.HEADLESS_FLAG);
		boolean headLessFlag = Boolean.parseBoolean(headLessValue);
		boolean selGrid = Boolean.parseBoolean(SelGridValue);
 
		try {
			switch (browser) {
			case "Chrome":
				// Clear cache and ensure WebDriverManager fetches the right driver
				try {
					WebDriverManager.chromedriver().clearDriverCache();
				} catch (Exception ex) {
					// ignore if not supported by current WDM version
				}
				WebDriverManager.chromedriver().setup();
 
				// debug print to know which chromedriver binary is used
				String drv = System.getProperty("webdriver.chrome.driver");
				objCU.printToConsole("Browser Driver executable downloaded");
				objCU.printToConsole("webdriver.chrome.driver -> " + drv);
 
				capabilities.setBrowserName(browser);
				String currentDir = System.getProperty("user.dir");
 
				ChromeOptions options = new ChromeOptions();
				System.setProperty("webdriver.chrome.whitelistedIps", "");
 
				downloadpath = currentDir + "/Download";
				options.addArguments("--ignore-certificate-errors");
				options.addArguments("--disable-extensions");
				options.addArguments("--allow-running-insecure-content");
				objCU.printToConsole("Started Options");
				
				LoggingPreferences logPrefs = new LoggingPreferences();
				logPrefs.enable(LogType.BROWSER, Level.ALL);
				HashMap<String, Object> chromePrefs = new HashMap<String, Object>();
				chromePrefs.put("profile.default_content_settings.popups", 0);
				chromePrefs.put("download.prompt_for_download", false);
				chromePrefs.put("download.default_directory", downloadpath);
				chromePrefs.put("download.directory_upgrade", true);
				chromePrefs.put("safebrowsing.enabled", true);
				chromePrefs.put("plugins.always_open_pdf_externally", true);
				chromePrefs.put("profile.content_settings.exceptions.automatic_downloads.*.setting", 1);
				chromePrefs.put("download.extensions_to_open", "xml,csv,xls,xlsx,doc,docx,txt");
				chromePrefs.put("profile.cookie_controls_mode", 0);
 
				objCU.printToConsole("Chrome Prefs enabled");
 
				options.setExperimentalOption("prefs", chromePrefs);
				options.addArguments("--incognito");
				options.addArguments("--start-maximized");
				options.addArguments("--enable-extensions");
				options.addArguments("disable-popup-blocking");
				options.addArguments("disable-infobars");
				options.addArguments("--disable-gpu");
				options.addArguments("--no-sandbox");
				options.addArguments("--disable-dev-shm-usage");
				options.addArguments("--remote-allow-origins=*");
				if (!headLessFlag) {
					options.addArguments("--start-maximized");
				} else {
					options.addArguments("--headless");
					options.addArguments("--window-size=1980,1080");
				}
 
				capabilities.setCapability(CapabilityType.ACCEPT_INSECURE_CERTS, true);
				capabilities.setCapability(ChromeOptions.CAPABILITY, options);
				capabilities.setCapability(CapabilityType.UNHANDLED_PROMPT_BEHAVIOUR,
						UnexpectedAlertBehaviour.ACCEPT);
 
				// Ensure options contains desired capabilities
				options.merge(new DesiredCapabilities());
				// debug grid info
				objCU.printToConsole("selGrid flag is: " + selGrid);
				objCU.printToConsole("nodeUrl: " + nodeUrl);
 
				// if selGrid true but nodeUrl empty - fallback to local and warn
				if (selGrid && (nodeUrl == null || nodeUrl.trim().isEmpty())) {
					objCU.printToConsole(
							"WARNING: selGrid=true but nodeUrl is empty. Falling back to local ChromeDriver.");
					selGrid = false;
				}
 
				if (selGrid) {
					try {
						objCU.printToConsole("Using remote node: " + nodeUrl);
						// pass options as capabilities to remote
						driver = new RemoteWebDriver(new java.net.URL(nodeUrl), options);
						driver.manage().window().maximize();
						driver.manage().timeouts().implicitlyWait(wt, TimeUnit.SECONDS);
					} catch (Exception e) {
						// if remote creation fails, log full error and attempt local fallback
						objCU.printToConsole("RemoteWebDriver creation failed: " + e.getMessage());
						objCU.printToConsole("Falling back to local ChromeDriver.");
						driver = new ChromeDriver(options);
						driver.manage().window().maximize();
						driver.manage().timeouts().implicitlyWait(wt, TimeUnit.SECONDS);
					}
				} else {
					driver = new ChromeDriver(options);
					driver.manage().window().maximize();
					driver.manage().timeouts().implicitlyWait(wt, TimeUnit.SECONDS);
				}
				objCU.printToConsole("Browser Launched");
				break;
 
			case "Firefox":
				WebDriverManager.firefoxdriver().setup();
				driver = new FirefoxDriver();
				getDriver().manage().timeouts().implicitlyWait(wt, TimeUnit.SECONDS);
				log.debug(browser + " browser launch sucessfully");
				break;
 
			case "Edge":
				WebDriverManager.edgedriver().setup();
				driver = new EdgeDriver();
				getDriver().manage().timeouts().implicitlyWait(wt, TimeUnit.SECONDS);
				log.debug(browser + " browser launch sucessfully");
				break;
 
			case "IE":
				WebDriverManager.iedriver().setup();
				driver = new InternetExplorerDriver();
				getDriver().manage().timeouts().implicitlyWait(wt, TimeUnit.SECONDS);
				log.debug(browser + " browser launch sucessfully");
				break;
 
			default:
				objCU.printToConsole("Browser value not recognized: " + browser + " - launching Chrome as fallback.");
				WebDriverManager.chromedriver().setup();
				driver = new ChromeDriver();
				getDriver().manage().timeouts().implicitlyWait(wt, TimeUnit.SECONDS);
				break;
			}
		} catch (Exception e) {
			log.info(e.getMessage());
			objCU.printToConsole("Exception in startBrowser: " + e.getMessage());
			// rethrowing could break testng @BeforeTest - we log and propagate as runtime
			throw new RuntimeException("startBrowser failed: " + e.getMessage(), e);
		}
 
		return getDriver();
	}
 
	@AfterTest(alwaysRun = true)
	public synchronized void tearDown() {
		try {
			if (driver != null) {
				driver.quit();
			}
			log.debug("Application Closed sucessfully");
			try {
				Runtime.getRuntime().exec("taskkill /F /IM chromedriver*");
			} catch (IOException e) {
				// ignore
			}
			ExtentReportBuilder.ConcludeTestSuite();
		} catch (Exception e) {
			try {
				Runtime.getRuntime().exec("taskkill /F /IM chromedriver32.exe");
				log.debug("Application Closed force-fully ");
			} catch (IOException err) {
				log.error("IOException in <tearDown> " + err.getMessage());
			}
		}
	}
 
	public static synchronized WebDriver getDriver() {
		return driver;
	}
}