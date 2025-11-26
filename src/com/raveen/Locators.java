package com.raveen;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "D:\\raveen\\chromedriver-win64\\chromedriver.exe"); //this part will done by selenium manager
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5)); //this will affect all the methods regarding the drive object
		
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		System.out.println(driver.getTitle());
		
		driver.findElement(By.id("inputUsername")).sendKeys("Raveen");
		driver.findElement(By.name("inputPassword")).sendKeys("hello123");
		driver.findElement(By.className("signInBtn")).click();
		System.out.println(driver.findElement(By.cssSelector("p.error")).getText());
		
		driver.findElement(By.linkText("Forgot your password?")).click();
		
		Thread.sleep(1000); //application should wait untill the animation is over. 
			
		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("Raveen");
		driver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("raveen@email.com");
		driver.findElement(By.xpath("//input[@placeholder='Phone Number']")).sendKeys("012345");
		//System.out.println(driver.getPageSource());
		driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
		System.out.println(driver.findElement(By.cssSelector(".infoMsg")).getText());
		
		driver.findElement(By.cssSelector(".go-to-login-btn")).click();
		
		Thread.sleep(1000); 
		
		driver.findElement(By.id("inputUsername")).sendKeys("Raveen");
		driver.findElement(By.name("inputPassword")).sendKeys("rahulshettyacademy");
		driver.findElement(By.id("chkboxOne")).click();
		driver.findElement(By.id("chkboxTwo")).click();
		driver.findElement(By.cssSelector(".signInBtn")).click();

	}

}
