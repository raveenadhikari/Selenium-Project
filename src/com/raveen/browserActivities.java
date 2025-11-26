package com.raveen;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class browserActivities {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "D:\\raveen\\chromedriver-win64\\chromedriver.exe"); //this part will done by selenium manager
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://google.com"); // get will wait till all the page is fully waited
		driver.navigate().to("https://rahulshettyacademy.com"); //navigate when ince the page is teher it continued on
		driver.navigate().back();
		driver.navigate().forward();
		}

}


