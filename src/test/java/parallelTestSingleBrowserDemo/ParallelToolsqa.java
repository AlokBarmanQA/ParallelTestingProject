package parallelTestSingleBrowserDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ParallelToolsqa {

	@Test
	public void chromeTestToolsqa() {
		System.out.println("chromeTestToolsqa: "+Thread.currentThread().getId());
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.demoqa.com");
		driver.findElement(By.xpath("//body/div[@id='app']/div[1]/div[1]/div[1]/a[1]/img[1]")).click();
		System.out.println(driver.getTitle());
		driver.quit();
	}
	
	@Test
	public void firefoxTestToolsqa() {
		System.out.println("firefoxTestToolsqa: "+Thread.currentThread().getId());
		WebDriverManager.firefoxdriver().setup();
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("https://www.demoqa.com");
		driver.findElement(By.xpath("//body/div[@id='app']/div[1]/div[1]/div[1]/a[1]/img[1]")).click();
		System.out.println(driver.getTitle());
		driver.quit();
	}
}
