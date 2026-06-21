import java.time.LocalDate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class FacebookDropDownTest {

    WebDriver driver;

    @Test
    public void dropdownTest() throws InterruptedException {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.facebook.com/campaign/landing.php");

        Thread.sleep(3000);

        // Date Dropdown
        WebElement dayDropdown = driver.findElement(By.id("day"));
        Select day = new Select(dayDropdown);

        // Select 5th item (index starts from 0)
        day.selectByIndex(4);

        String fifthDay = day.getFirstSelectedOption().getText();
        System.out.println("5th Item from Date Dropdown : " + fifthDay);

        // Current Month
        LocalDate currentDate = LocalDate.now();
        int currentMonth = currentDate.getMonthValue();

        WebElement monthDropdown = driver.findElement(By.id("month"));
        Select month = new Select(monthDropdown);

        month.selectByValue(String.valueOf(currentMonth));

        String currentMonthName =
                month.getFirstSelectedOption().getText();

        System.out.println("Current Month : " + currentMonthName);

        // Previous Year
        int previousYear = currentDate.getYear() - 1;

        WebElement yearDropdown = driver.findElement(By.id("year"));
        Select year = new Select(yearDropdown);

        year.selectByVisibleText(String.valueOf(previousYear));

        System.out.println("Previous Year : " + previousYear);

        Thread.sleep(3000);

        driver.quit();
    }
}
