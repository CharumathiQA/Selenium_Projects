package com.selenium.browserLevel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigation {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.navigate().to("https://www.google.co.in");
		Thread.sleep(3000);
	    driver.navigate().back();
		Thread.sleep(3000);
	    driver.navigate().forward();
		Thread.sleep(3000);
	    driver.navigate().refresh();
		

	}

}
