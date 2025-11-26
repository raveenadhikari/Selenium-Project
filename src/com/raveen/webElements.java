package com.raveen;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class webElements {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "D:\\raveen\\chromedriver-win64\\chromedriver.exe"); //this part will done by selenium manager
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5)); //this will affect all the methods regarding the drive object
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		
		WebElement staticDropdown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
		//select static drop downs 
		Select dropdown = new Select(staticDropdown);
		dropdown.selectByIndex(3);
		dropdown.selectByVisibleText("AED");
		
		//next drop down where + passengers
		driver.findElement(By.id("divpaxinfo")).click();
		Thread.sleep(1000);
		for (int i = 0 ;i<4;i++) {
			driver.findElement(By.id("hrefIncAdt")).click();
			Thread.sleep(1000);
			
		}
		driver.findElement(By.id("btnclosepaxoption")).click();
		
		//selecting dynamic drop downs
		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
		//driver.findElement(By.xpath("//select[@id='ctl00_mainContent_ddl_originStation1']/option[@value='MAA']")).click();	
		driver.findElement(By.xpath("//a[contains(.,'Chennai')]")).click();
		Thread.sleep(500);
		driver.findElement(By.xpath("//a[contains(.,'Kanpur')]")).click();
		
		WebElement bodyElement = driver.findElement(By.tagName("body"));
        bodyElement.click();
		
        
        // handling auto suggestive drop downs
        driver.findElement(By.id("autosuggest")).sendKeys("ind");
		Thread.sleep(2000);
		
		
		
		
		
				
	}

}
