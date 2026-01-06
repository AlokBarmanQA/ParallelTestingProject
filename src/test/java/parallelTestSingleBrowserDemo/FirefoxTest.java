package parallelTestSingleBrowserDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FirefoxTest {
	
	public WebDriver driver;
	
	@BeforeMethod
	public void setup() {
		WebDriverManager.firefoxdriver().setup();
		driver = new FirefoxDriver();
		driver.manage().window().maximize();
	}
	@Test
	public void chromeTestMethod() throws InterruptedException {
		System.out.println("Firefox Test: "+Thread.currentThread().getId());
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
