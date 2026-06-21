package com.AgeCalculatorProject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AgeCalculatorTest {

	public static void main(String[] args) throws InterruptedException{
		//Launch Chrome Browser
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		//Open URL
		driver.get("https://www.easycalculation.com/index.php");
		
		//Click Age Calculator
		driver.findElement(By.xpath("//a[@href='https://www.easycalculation.com/date-day/age-calculator.php'][normalize-space()='Age Calculator']")).click();
		
		//Count Links 
		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println("Total Links: " + links.size());
		System.out.println("\nFirst 10 Links: ");
		for (int i = 1; i <= 10 && i < links.size(); i++) {
			System.out.println(links.get(i).getAttribute("href"));
		}
		
		//Count Images
		List<WebElement> images = driver.findElements(By.tagName("img"));
		System.out.println("\nTotal Images: " + images.size());
		System.out.println("\nFirst 5 Images: ");
		for (int i = 1; i <= 5 && i < images.size(); i++) {
			System.out.println(images.get(i).getAttribute("src"));
		}
		
		//Enter Date + Month + Year
		driver.findElement(By.id("i21")).sendKeys("15");
		driver.findElement(By.id("i22")).sendKeys("08");
		driver.findElement(By.xpath("//input[@id='i23']")).sendKeys("1947");
		
		Thread.sleep(3000);
		
		//Click GO button
		driver.findElement(By.xpath("//input[@name='but']")).click();
		Thread.sleep(3000);
		System.out.println("Age calculated successfully");
		
		//Print Result
		System.out.println("\n======AGE DETAILS======");
		String age = driver.findElement(By.id("r1")).getAttribute("value");
		System.out.println("Your Age is: " + age);
		
		String ageDays = driver.findElement(By.id("r4")).getAttribute("value");
		System.out.println("Your Age is: " + ageDays);
		
		String ageHours = driver.findElement(By.id("r3")).getAttribute("value");
		System.out.println("Your Age is: " + ageHours);
		
		String ageMinutes = driver.findElement(By.id("r2")).getAttribute("value");
		System.out.println("Your Age is: " + ageMinutes);
		
		
		//Click Reset button
		driver.findElement(By.xpath("//input[@onclick='clearall()']")).click();
		System.out.println("\nReset Button Clicked");
		
		//Close browser
		driver.quit();
	}
}