package com.test;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class SpiceJetTest {

	WebDriver driver;

	@Parameters("browser")
	@BeforeMethod
	public void setup() {

		// Setup Chrome Browser
		driver = new ChromeDriver();
		driver.manage().window().maximize();

		// Implicit Wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.spicejet.com/");
	}

	@Test
	public void bookFlightTest() throws InterruptedException, IOException {

		// FROM CITY
		driver.findElement(By.xpath("//div[contains(text(),'From')]")).click();
		driver.findElement(By.xpath("//div[normalize-space()='DEL']")).click();
		Thread.sleep(2000);

		// TO CITY
		driver.findElement(By.xpath("//div[contains(text(),'To')]")).click();
		driver.findElement(By.xpath("//div[normalize-space()='BOM']")).click();
		Thread.sleep(2000);
		
		// SELECT DATE (5 days from today)
		LocalDateTime date = LocalDateTime.now().plusDays(5);
		String day = String.valueOf(date.getDayOfMonth());

		driver.findElement(By.xpath("//div[contains(@data-testid,'calendar-day-" + day + "')]")).click();

		// PASSENGERS
		driver.findElement(By.xpath("//div[text()='Passengers']")).click();

		// Select 5 Adults (default is 1, so click + 4 times)
		for (int i = 1; i < 5; i++) {
			driver.findElement(By.xpath("//div[@data-testid='Adult-testID-plus-one-cta']")).click();
		}

		// SEARCH FLIGHT
		driver.findElement(By.xpath("//div[text()='Search Flight']")).click();

		Thread.sleep(5000);

		// SELECT FIRST FLIGHT & CLICK CONTINUE
		driver.findElement(By.xpath("(//div[text()='Continue'])[1]")).click();

		Thread.sleep(3000);

		// CONTACT DETAILS (Sample)
		driver.findElement(By.name("firstName")).sendKeys("Keshav");
		driver.findElement(By.name("lastName")).sendKeys("Agarwal");
		driver.findElement(By.name("phone")).sendKeys("9999999999");

		// CONTINUE BUTTON
		driver.findElement(By.xpath("//div[text()='Continue']")).click();

		// TAKE SCREENSHOT
		takeScreenshot("SpiceJetBooking");
	}

	// Screenshot Method
	public void takeScreenshot(String fileName) throws IOException {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("screenshots/" + fileName + ".png");
		FileUtils.copyFile(src, dest);
	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

}