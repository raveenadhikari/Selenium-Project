package com.raveen;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.WebDriver;
public class SeleniumIntro {

	public static void main(String[] args) {
		// 1. Invoking the browser
		// Chrome -> ChromeDriver
		// all WebDriver methods + own class methods
		
		//Chrome Driver
		//chromedriver.exe -- this will convert Selenium code to browser native 
		//Selenium manager -- this will manage cromedriver 
		
		//System.setProperty("webdriver.chrome.driver", "D:\\raveen\\chromedriver-win64\\chromedriver.exe"); //this part will done by selenium manager
		//WebDriver driver = new ChromeDriver();
		
		//Firefox Driver
		//System.setProperty("webdriver.gecko.driver", "D:\\raveen\\firefox-driver\\geckodriver.exe");
		//WebDriver driver = new FirefoxDriver();
		
		
		System.setProperty("webdriver.edge.driver", "D:\\raveen\\edgeDriver\\msedgedriver.exe");
		WebDriver driver = new EdgeDriver();
		
		
		 
		driver.get("https://raveenadhikari.vercel.app/");
		System.out.println(driver.getTitle());
		
		driver.close();

	}

}
