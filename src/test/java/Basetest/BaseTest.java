package Basetest;

import java.lang.reflect.Method;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import saucedemo.core.ExtentManager;

public class BaseTest {
	protected WebDriver driver;
	private static ExtentReports extent;
	private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
	
	@BeforeSuite
    public void beforeSuite() {
        extent = ExtentManager.getExtent();
    }
	
	@AfterSuite
	public void afterSuite() {
		if(extent != null)extent.flush();
	}
	
	@BeforeMethod
	public void setUp(Method method) {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		ExtentTest extentTest = extent.createTest(method.getName());
        test.set(extentTest);

        test.get().info("Abriendo navegador");
	}
	
}
