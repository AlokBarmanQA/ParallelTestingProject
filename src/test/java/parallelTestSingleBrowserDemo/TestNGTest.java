package parallelTestSingleBrowserDemo;

import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;

public class TestNGTest {
	
	public WebDriver driver;
	
	@BeforeMethod
	public void setup() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}
	@Test(threadPoolSize=4, invocationCount=4, timeOut=9000)
//	@Test
	public void chromeTestMethod() throws InterruptedException {
		System.out.println("Chrome Test with threadPoolSize=4, invocationCount=4: "+Thread.currentThread().getId());
		driver.get("https://demoqa.com");
		Thread.sleep(3000);
		System.out.println(driver.getTitle());
		Thread.sleep(3000);
		driver.findElement(By.xpath("//body/div[@id='app']/div[1]/div[1]/div[1]/a[1]/img[1]")).click();
		Thread.sleep(3000);
	}
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}
}
